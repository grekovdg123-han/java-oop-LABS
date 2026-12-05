# Лабораторные работы по ООП

Проект на Java 21 и Maven. Выполнены лабораторные работы №1–8. Новые работы №5–8 находятся в пакетах `com.mycompany.lab05`–`com.mycompany.lab08` и продолжают структуру первых четырёх работ.

| Работа | Тема | Индивидуальное задание |
| --- | --- | --- |
| №5 | Generics | `TreeMap<K extends Comparable<K>, V>` — двоичное дерево поиска |
| №6 | Исключения и логирование | Пользователи, собственные исключения, SLF4J + Logback |
| №7 | CSV | Чтение и очистка списка пользователей, статистика, маскировка пароля |
| №8 | JSON/XML | Jackson, чтение и запись, преобразование CSV → JSON |

Для запуска из корня проекта:

```bash
mvn compile
mvn exec:java -Dexec.mainClass=com.mycompany.lab05.Lab05Main
mvn exec:java -Dexec.mainClass=com.mycompany.lab06.Lab06Main
mvn exec:java -Dexec.mainClass=com.mycompany.lab07.Lab07Main
mvn exec:java -Dexec.mainClass=com.mycompany.lab08.Lab08Main
```

Пример входных данных — `src/main/resources/users.csv` (50 корректных записей, три некорректные и один дубликат). Лабораторные №7 и №8 сохраняют результаты в `target/`. Пароли в очищенном CSV заменяются на `********`, а в JSON/XML не записываются.
