public class DigitalMedia extends LibraryItem implements Borrowable {
    private int fileSize; // MB
    private String format;
    private boolean isBorrowed = false;

    public DigitalMedia(String title, int year, int fileSize, String format) {
        super(title, year);
        this.fileSize = fileSize;
        this.format = format;
    }

    @Override
    public void showInfo() {
        System.out.println("Digital Media: " + title + " (" + year + 
                           "), Size: " + fileSize + "MB, Format: " + format);
    }

    @Override
    public void borrow() {
        if (!isBorrowed) {
            isBorrowed = true;
            System.out.println("Digital Media \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Digital Media \"" + title + "\" sedang dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if (isBorrowed) {
            isBorrowed = false;
            System.out.println("Digital Media \"" + title + "\" berhasil dikembalikan.");
        } else {
            System.out.println("Digital Media \"" + title + "\" belum dipinjam.");
        }
    }
}