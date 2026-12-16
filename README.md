# Лабораторные работы по ООП — квартиры

Проект на Java 21 и Maven. Во всех лабораторных №1–10 сохраняется предметная область варианта 5 первых работ: квартиры, площадь, адрес, комнаты и цена. Задания №5–10 адаптированы к этой предметной области с сохранением изучаемых технологий.

| Работа | Тема | Выполнение на квартирах |
| --- | --- | --- |
| №5 | Generics | `Pair`, `Repository<Apartment>` и дерево `TreeMap<Double, Apartment>` по площади |
| №6 | Исключения и логирование | Проверка полей квартиры, собственные исключения и репозиторий с SLF4J/Logback |
| №7 | CSV | Чтение через BufferedReader и Stream API, обработка ошибочных строк, дубликатов и запись очищенного файла |
| №8 | JSON/XML | Сериализация квартир через Jackson и преобразование CSV → JSON/XML |
| №9 | Многопоточность | Склад квартир: 3 производителя и 3 потребителя по 1000 операций |
| №10 | ExecutorService и Future | Загрузка 8 CSV-файлов пулом из 4 потоков, удаление повторов по id и выборка свободных квартир |

Для запуска из корня проекта:

```bash
mvn compile
mvn exec:java -Dexec.mainClass=com.mycompany.lab05.Lab05Main
mvn exec:java -Dexec.mainClass=com.mycompany.lab06.Lab06Main
mvn exec:java -Dexec.mainClass=com.mycompany.lab07.Lab07Main
mvn exec:java -Dexec.mainClass=com.mycompany.lab08.Lab08Main
mvn exec:java -Dexec.mainClass=com.mycompany.lab09.Lab09Main
mvn exec:java -Dexec.mainClass=com.mycompany.lab09.WarehouseCheck
mvn exec:java -Dexec.mainClass=com.mycompany.lab09.LockComparison
mvn exec:java -Dexec.mainClass=com.mycompany.lab10.Lab10Main
```

Для №7 используется `src/main/resources/apartments.csv`: 50 корректных квартир, 5 ошибочных строк и 1 дубликат. Результаты №6–8 записываются в `target/`. Для №10 в `src/main/resources/lab10/` лежат восемь учебных CSV по 3000 квартир. Всего 24 000 уникальных квартир, из них 8 000 свободны (FREE). Время последовательной и параллельной загрузки зависит от компьютера.
