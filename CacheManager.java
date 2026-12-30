// Cache page sample object
class Page {
    private int time;
    private String content;

    public Page(int time, String content) {
        this.time = time;
        this.content = content;
    }

    public int getTime() {
        return time;
    }

    public String getContent() {
        return content;
    }

    public void show() {
        System.out.print("[" + time + "] " + content);
    }
}

// Cache sample object
class Cache {
    private int size;
    private Page[] buffer;
    private PageSwapper swapper;

    public Cache(int size) {
        this.size = size;
        buffer = new Page[size];
        for (int i = 0; i < size; i++) {
            buffer[i] = null;
        }
        swapper = new FIFOPageSwapper(); // default page swapper algorithm
    }

    public int getSize() {
        return size;
    }

    public Page getPage(int idx) {
        if ((idx >= 0) && (idx < size)) {
            return buffer[idx];
        } else {
            return null;
        }
    }

    public void setPage(int idx, Page page) {
        if ((idx >= 0) && (idx < size)) {
            buffer[idx] = page;
        }
    }

    public void setPageSwapper(PageSwapper swapper) {
        this.swapper = swapper;
    }

    public void swap(Page page) {
        swapper.swap(this, page);
    }

    public void show() {
        System.out.println("--------------------");
        for (int i = 0; i < size; i++) {
            System.out.print("[" + i + "]");
            if (buffer[i] != null) {
                buffer[i].show();
            } else {
                System.out.print("Empty");
            }
            System.out.println();
        }
    }
}

// Abstract strategy interface
interface PageSwapper {
    public void swap(Cache cache, Page page);
}

// Concrete FIFO strategy
class FIFOPageSwapper implements PageSwapper {
    public void swap(Cache cache, Page page) {
        int size = cache.getSize();
        int slot = 0;
        Page t_page = cache.getPage(0);
        int t_time, t_time2;
        if (t_page == null) {
            cache.setPage(0, page);
            return;
        }
        t_time = t_page.getTime();
        for (int i = 1; i < size; i++) {
            t_page = cache.getPage(i);
            if (t_page == null) {
                cache.setPage(i, page);
                return;
            }
            t_time2 = t_page.getTime();
            if (t_time > t_time2) { // the current page is older
                t_time = t_time2;
                slot = i;
            }
        }
        cache.setPage(slot, page);
    }
}

// Concrete FILO strategy
class FILOPageSwapper implements PageSwapper {
    public void swap(Cache cache, Page page) {
        int size = cache.getSize();
        int slot = 0;
        Page t_page = cache.getPage(0);
        int t_time, t_time2;
        if (t_page == null) {
            cache.setPage(0, page);
            return;
        }
        t_time = t_page.getTime();
        for (int i = 1; i < size; i++) {
            t_page = cache.getPage(i);
            if (t_page == null) {
                cache.setPage(i, page);
                return;
            }
            t_time2 = t_page.getTime();
            if (t_time < t_time2) { // the current page is newer
                t_time = t_time2;
                slot = i;
            }
        }
        cache.setPage(slot, page);
    }
}

public class CacheManager {
    public static void main(String[] args) {
        Cache webcache = new Cache(5);
        webcache.swap(new Page(0, "US Election 2020"));
        webcache.swap(new Page(1, "Donald Trump vs Joe Biden"));
        webcache.swap(new Page(2, "Donald Trump wins Florida"));
        webcache.show();
        webcache.swap(new Page(3, "Joe Biden wins California"));
        webcache.swap(new Page(4, "Donald Trump wins Texas"));
        webcache.show();
        webcache.swap(new Page(5, "Joe Biden wins New York"));
        webcache.swap(new Page(6, "Donald Trump wins Montana"));
        webcache.show();
        webcache.setPageSwapper(new FILOPageSwapper());
        webcache.swap(new Page(7, "Donald Trump wins Kansas"));
        webcache.show();
        webcache.swap(new Page(8, "Joe Biden wins Oregon"));
        webcache.show();
    }
}
