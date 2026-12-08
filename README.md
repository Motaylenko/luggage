# Java-програма обліку розміщення багажу камери схову з використанням СКБД MongoDB

## Кроки для виконання
1. Завантажте і встановіть Java Development Kit 17 for Windows.
1. Завантажте Maven з https://archive.apache.org/dist/maven/maven-3/3.9.10/binaries/apache-maven-3.9.10-bin.zip і розпакуйте його на локальний комп'ютер.
1. В Windows в параметрах системи додайте змінну користувача `MAVEN_HOME=<шлях до папки з Maven>`.
1. В Windows в параметрах системи додайте `<шлях до папки з Maven>\bin` в змінну користувача `Path`.
1. Встановіть СКБД MongoDB Community Server вибравши варіант установки Complete -> "Run service as Network Service user".
1. Встановіть MongoDB Compass (GUI).
1. Створіть базу даних `luggage-db` і колекцію в ній `luggage-storage`.
1. Зберіть програму використовуючи команду `mvn clean install`.
1. Запустіть програму за допомогою команди `mvn exec:java -D"exec.mainClass=com.luggage.LuggageApplication"`.

## Результати виконання програми
```
PS C:\Users\Oleksandr Motailenko\Documents\GitHub\luggage> mvn clean install
[INFO] Scanning for projects...
[INFO] 
[INFO] ------------------------< com.luggage:luggage >-------------------------
[INFO] Building luggage 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- clean:3.2.0:clean (default-clean) @ luggage ---
[INFO] Deleting C:\Users\Oleksandr Motailenko\Documents\GitHub\luggage\target
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ luggage ---
[INFO] Copying 2 resources from src\main\resources to target\classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ luggage ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 3 source files with javac [debug target 17] to target\classes
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ luggage ---
[INFO] skip non existing resourceDirectory C:\Users\Oleksandr Motailenko\Documents\GitHub\luggage\src\test\resources
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ luggage ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 1 source file with javac [debug target 17] to target\test-classes
[INFO] 
[INFO] --- surefire:3.2.5:test (default-test) @ luggage ---
[INFO] Using auto detected provider org.apache.maven.surefire.junit.JUnit3Provider
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.luggage.AppTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.020 s -- in com.luggage.AppTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] 
[INFO] --- jar:3.4.1:jar (default-jar) @ luggage ---
[INFO] Building jar: C:\Users\Oleksandr Motailenko\Documents\GitHub\luggage\target\luggage-1.0-SNAPSHOT.jar
[INFO] 
[INFO] --- install:3.1.2:install (default-install) @ luggage ---
[INFO] Installing C:\Users\Oleksandr Motailenko\Documents\GitHub\luggage\pom.xml to C:\Users\Oleksandr Motailenko\.m2\repository\com\luggage\luggage\1.0-SNAPSHOT\luggage-1.0-SNAPSHOT.pom
[INFO] Installing C:\Users\Oleksandr Motailenko\Documents\GitHub\luggage\target\luggage-1.0-SNAPSHOT.jar to C:\Users\Oleksandr Motailenko\.m2\repository\com\luggage\luggage\1.0-SNAPSHOT\luggage-1.0-SNAPSHOT.jar
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  4.939 s
[INFO] Finished at: 2026-12-09T01:21:50+02:00
[INFO] ------------------------------------------------------------------------
PS C:\Users\Oleksandr Motailenko\Documents\GitHub\luggage> mvn exec:java -D"exec.mainClass=com.luggage.LuggageApplication"
[INFO] Scanning for projects...
[INFO] 
[INFO] ------------------------< com.luggage:luggage >-------------------------
[INFO] Building luggage 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- exec:3.8.0:java (default-cli) @ luggage ---

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v2.5.4)

2026-12-09 01:21:53.867  INFO 31268 --- [lication.main()] com.luggage.LuggageApplication           : Starting LuggageApplication using Java 17.0.21.1 on AcerN5 with PID 31268 (C:\Users\Oleksandr Motailenko\Documents\GitHub\luggage\target\classes started by Oleksandr Motailenko in C:\Users\Oleksandr Motailenko\Documents\GitHub\luggage)
2026-12-09 01:21:53.869  INFO 31268 --- [lication.main()] com.luggage.LuggageApplication           : No active profile set, falling back to default profiles: default
2026-12-09 01:21:54.252  INFO 31268 --- [lication.main()] .s.d.r.c.RepositoryConfigurationDelegate : Bootstrapping Spring Data MongoDB repositories in DEFAULT mode.
2026-12-09 01:21:54.306  INFO 31268 --- [lication.main()] .s.d.r.c.RepositoryConfigurationDelegate : Finished Spring Data repository scanning in 49 ms. Found 1 MongoDB repository interfaces.
2026-12-09 01:21:54.685  INFO 31268 --- [lication.main()] org.mongodb.driver.cluster               : Cluster created with settings {hosts=[localhost:27017], mode=SINGLE, requiredClusterType=UNKNOWN, serverSelectionTimeout='30000 ms'}
2026-12-09 01:21:54.761  INFO 31268 --- [localhost:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:2, serverValue:48}] to localhost:27017
2026-12-09 01:21:54.761  INFO 31268 --- [localhost:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:1, serverValue:49}] to localhost:27017
2026-12-09 01:21:54.761  INFO 31268 --- [localhost:27017] org.mongodb.driver.cluster               : Monitor thread successfully connected to server with description ServerDescription{address=localhost:27017, type=STANDALONE, state=CONNECTED, ok=true, minWireVersion=0, maxWireVersion=25, maxDocumentSize=16777216, logicalSessionTimeoutMinutes=30, roundTripTimeNanos=25102700}
2026-12-09 01:21:55.064  INFO 31268 --- [lication.main()] com.luggage.LuggageApplication           : Started LuggageApplication in 1.584 seconds (JVM running for 4.759)
1. Додати дані розміщення багажу з CSV-файлу
2. Подивитись розміщення багажу
3. Видалити дані розміщення багажу
4. Вихід
Введіть номер команди (1-4): 1
2026-12-09 01:21:55.164  INFO 31268 --- [lication.main()] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:3, serverValue:50}] to localhost:27017
12 документів з рядками розміщення багажу завантажено з CSV.
1. Додати дані розміщення багажу з CSV-файлу
2. Подивитись розміщення багажу
3. Видалити дані розміщення багажу
4. Вихід
Введіть номер команди (1-4): 2
Знайдено 12 документів розміщення багажу:
LuggageStorage { id="6b189113efcbb20fb76d78d8"
 receiptNumber="1501"
 dateReceived="2026-09-02"
 passenger="Лідія Коваль"
 lockerNumber="11"
 section="Мала"
 maxWeightKg="15"
 floor="1"
 location="Ліве крило"
 storageHours="3"
 luggageItems="Валіза синя; Парасоля чорна"
}
LuggageStorage { id="6b189113efcbb20fb76d78d9"
 receiptNumber="1501"
 dateReceived="2026-09-02"
 passenger="Лідія Коваль"
 lockerNumber="12"
 section="Мала"
 maxWeightKg="15"
 floor="1"
 location="Ліве крило"
 storageHours="5"
 luggageItems="Рюкзак зелений"
}
LuggageStorage { id="6b189113efcbb20fb76d78da"
 receiptNumber="1502"
 dateReceived="2026-09-03"
 passenger="Олег Білик"
 lockerNumber="12"
 section="Мала"
 maxWeightKg="15"
 floor="1"
 location="Ліве крило"
 storageHours="4"
 luggageItems="Сумка спортивна; Пакет білий"
}
LuggageStorage { id="6b189113efcbb20fb76d78db"
 receiptNumber="1502"
 dateReceived="2026-09-03"
 passenger="Олег Білик"
 lockerNumber="31"
 section="Велика"
 maxWeightKg="30"
 floor="2"
 location="Праве крило"
 storageHours="6"
 luggageItems="Валіза сіра"
}
LuggageStorage { id="6b189113efcbb20fb76d78dc"
 receiptNumber="1503"
 dateReceived="2026-09-05"
 passenger="Іванна Ткач"
 lockerNumber="11"
 section="Мала"
 maxWeightKg="15"
 floor="1"
 location="Ліве крило"
 storageHours="2"
 luggageItems="Рюкзак червоний; Парасоля жовта"
}
LuggageStorage { id="6b189113efcbb20fb76d78dd"
 receiptNumber="1503"
 dateReceived="2026-09-05"
 passenger="Іванна Ткач"
 lockerNumber="32"
 section="Велика"
 maxWeightKg="30"
 floor="2"
 location="Праве крило"
 storageHours="8"
 luggageItems="Валіза велика"
}
LuggageStorage { id="6b189113efcbb20fb76d78de"
 receiptNumber="1504"
 dateReceived="2026-09-07"
 passenger="Олег Білик"
 lockerNumber="31"
 section="Велика"
 maxWeightKg="30"
 floor="2"
 location="Праве крило"
 storageHours="5"
 luggageItems="Сумка чорна; Пакет синій"
}
LuggageStorage { id="6b189113efcbb20fb76d78df"
 receiptNumber="1504"
 dateReceived="2026-09-07"
 passenger="Олег Білик"
 lockerNumber="32"
 section="Велика"
 maxWeightKg="30"
 floor="2"
 location="Праве крило"
 storageHours="7"
 luggageItems="Рюкзак малий"
}
LuggageStorage { id="6b189113efcbb20fb76d78e0"
 receiptNumber="1505"
 dateReceived="2026-09-09"
 passenger="Лідія Коваль"
 lockerNumber="11"
 section="Мала"
 maxWeightKg="15"
 floor="1"
 location="Ліве крило"
 storageHours="4"
 luggageItems="Валіза біла"
}
LuggageStorage { id="6b189113efcbb20fb76d78e1"
 receiptNumber="1505"
 dateReceived="2026-09-09"
 passenger="Лідія Коваль"
 lockerNumber="31"
 section="Велика"
 maxWeightKg="30"
 floor="2"
 location="Праве крило"
 storageHours="6"
 luggageItems="Сумка дорожня; Парасоля зелена"
}
LuggageStorage { id="6b189113efcbb20fb76d78e2"
 receiptNumber="1501"
 dateReceived="2026-09-02"
 passenger="Лідія Коваль"
 lockerNumber="32"
 section="Велика"
 maxWeightKg="30"
 floor="2"
 location="Праве крило"
 storageHours="4"
 luggageItems="Рюкзак зелений"
}
LuggageStorage { id="6b189113efcbb20fb76d78e3"
 receiptNumber="1503"
 dateReceived="2026-09-05"
 passenger="Іванна Ткач"
 lockerNumber="12"
 section="Мала"
 maxWeightKg="15"
 floor="1"
 location="Ліве крило"
 storageHours="6"
 luggageItems="Сумка спортивна; Пакет білий"
}
1. Додати дані розміщення багажу з CSV-файлу
2. Подивитись розміщення багажу
3. Видалити дані розміщення багажу
4. Вихід
Введіть номер команди (1-4): 3
Дані розміщення багажу видалено.
1. Додати дані розміщення багажу з CSV-файлу
2. Подивитись розміщення багажу
3. Видалити дані розміщення багажу
4. Вихід
Введіть номер команди (1-4): 1
12 документів з рядками розміщення багажу завантажено з CSV.
1. Додати дані розміщення багажу з CSV-файлу
2. Подивитись розміщення багажу
3. Видалити дані розміщення багажу
4. Вихід
Введіть номер команди (1-4): 4
2026-12-09 01:21:55.278  INFO 31268 --- [ionShutdownHook] org.mongodb.driver.connection            : Closed connection [connectionId{localValue:3, serverValue:50}] to localhost:27017 because the pool has been closed.
```
