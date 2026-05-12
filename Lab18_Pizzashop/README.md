# Lab18 — Mongol Pizza Shop (Design Patterns)

## Хөрвүүлэх
```
javac -encoding UTF-8 -d out/ $(find src -name "*.java")
```

## Ажиллуулах
```
java -cp out pizzashop.Main
```

## Ашигласан загварууд
- **Factory Method** — `PizzaFactory`: пицца төрөл бүтээх
- **Decorator** — `ExtraCheese`, `Mushroom`, `Olives`, `Jalapeno`: нэмэлт найрлага
- **Strategy** — `CashPayment`, `CardPayment`, `QpayPayment`: төлбөрийн арга
- **Singleton** — `OrderLogger`: нэгдсэн лог бичилт
- **Observer** (Bonus) — `KitchenObserver`, `DeliveryObserver`: захиалгын мэдэгдэл
- **Adapter** (Bonus) — `ReceiptPrinterAdapter`: хуучин хэвлэгч дасан зохицуулах
