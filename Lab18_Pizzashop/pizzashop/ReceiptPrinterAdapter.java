package pizzashop;

/**
 * Хуучин хэвлэгчийн класс — өөрчлөх боломжгүй гэж үзнэ.
 */
class LegacyPrinter {
    public void printRaw(byte[] data) {
        System.out.write(data, 0, data.length);
        System.out.println();
    }
}

/**
 * Шинэ интерфейс — бидний систем ашиглах хэлбэр.
 */
interface Printer {
    void print(String text);
}

/**
 * Adapter загвар — LegacyPrinter-ийг Printer интерфейст нийцүүлнэ.
 */
public class ReceiptPrinterAdapter implements Printer {
    private LegacyPrinter legacyPrinter;

    public ReceiptPrinterAdapter() {
        this.legacyPrinter = new LegacyPrinter();
    }

    public void print(String text) {
        legacyPrinter.printRaw(text.getBytes());
    }
}
