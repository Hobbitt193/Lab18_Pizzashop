# Bonus — Observer & Adapter загварууд

## Observer (§6.1 — +15 оноо)
- `OrderObserver` интерфейс: `onNewOrder(Order order)`
- `KitchenObserver`: "Гал тогоо: ... бэлтгэж эхэллээ."
- `DeliveryObserver`: "Хүргэлт: 30 минутын дараа очно."
- `Order` классад `addObserver()` аргаар нэмж, `checkout()`-д бүгдийг дуудна.

## Adapter (§6.2 — +5 оноо)
- `LegacyPrinter`: `printRaw(byte[] data)` — хуучин API
- `Printer` интерфейс: `print(String text)` — шинэ API
- `ReceiptPrinterAdapter`: LegacyPrinter-ийг Printer болгон хувиргана.
