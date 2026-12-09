# Java-програма обліку розміщення багажу камери схову з використанням СКБД MongoDB

## Кроки для виконання
1. Завантажте і встановіть Java Development Kit 17 (або новішу версію) для Windows.
1. Завантажте Maven з https://archive.apache.org/dist/maven/maven-3/3.9.10/binaries/apache-maven-3.9.10-bin.zip і розпакуйте його на локальний комп'ютер.
1. В Windows в параметрах системи додайте змінну користувача `MAVEN_HOME=<шлях до папки з Maven>`.
1. В Windows в параметрах системи додайте `<шлях до папки з Maven>\bin` в змінну користувача `Path`.
1. Встановіть СКБД MongoDB Community Server вибравши варіант установки Complete -> "Run service as Network Service user".
1. Встановіть MongoDB Compass (GUI).
1. Створіть базу даних `luggage-db` і колекцію в ній `luggage-storage`.
1. Зберіть програму використовуючи команду `mvn clean install`.
1. Запустіть програму за допомогою команди `mvn exec:java`.

## Налаштування `MONGO_URI`

За замовчуванням програма використовує адресу `mongodb://localhost:27017/luggage-db` для підключення до локальної бази даних.

### Підключення до MongoDB Atlas

Для підключення до MongoDB Atlas потрібно записати connection string кластера в змінну середовища `MONGO_URI`, наприклад:

```text
mongodb+srv://<db-username>:<db-password>@<cluster-url>/luggage-db?retryWrites=true&w=majority
```

Порядок налаштування:
1. Створіть кластер у MongoDB Atlas (тариф Free).
1. Створіть користувача бази даних у розділі Database & Network Access і збережіть пароль.
1. Скопіюйте connection string з кнопки Connect -> Drivers (або Get connection string) і збережіть його.
1. Створіть базу даних `luggage-db` і колекцію `luggage-storage` в розділі Data Explorer.
1. Підставте в URI свої `username`, `password` і назву бази даних `luggage-db` та збережіть у змінній середовища `MONGO_URI`.
1. Визначте зовнішню IP-адресу (`curl -s https://api.ipify.org && echo`) і додайте її в Network Access.

Приклад запуску з MongoDB Atlas.

Windows Command Prompt:

```cmd
set MONGO_URI=mongodb+srv://db-username:db-password@luggage.vxcp1ba.mongodb.net/luggage-db?retryWrites=true^&w=majority
mvn exec:java
```

PowerShell:

```powershell
$env:MONGO_URI="mongodb+srv://db-username:db-password@luggage.vxcp1ba.mongodb.net/luggage-db?retryWrites=true&w=majority"
mvn exec:java
```

Linux/macOS:

```bash
export MONGO_URI="mongodb+srv://db-username:db-password@luggage.vxcp1ba.mongodb.net/luggage-db?retryWrites=true&w=majority"
mvn exec:java
```

Примітка: якщо пароль містить спеціальні символи, їх потрібно URL-кодувати в connection string. Наприклад, символ `@` потрібно замінити на `%40`.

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
[INFO] Total time:  6.389 s
[INFO] Finished at: 2026-12-09T02:00:26+02:00
[INFO] ------------------------------------------------------------------------
PS C:\Users\Oleksandr Motailenko\Documents\GitHub\luggage> mvn exec:java
[INFO] Scanning for projects...
[INFO] 
[INFO] ------------------------< com.luggage:luggage >-------------------------
[INFO] Building luggage 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- exec:3.5.0:java (default-cli) @ luggage ---

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v2.5.4)

2026-12-09 02:00:30.788  INFO 32124 --- [lication.main()] com.luggage.LuggageApplication           : Starting LuggageApplication using Java 17.0.21.1 on AcerN5 with PID 32124 (C:\Users\Oleksandr Motailenko\Documents\GitHub\luggage\target\classes started by Oleksandr Motailenko in C:\Users\Oleksandr Motailenko\Documents\GitHub\luggage)
2026-12-09 02:00:30.792  INFO 32124 --- [lication.main()] com.luggage.LuggageApplication           : No active profile set, falling back to default profiles: default
2026-12-09 02:00:31.303  INFO 32124 --- [lication.main()] .s.d.r.c.RepositoryConfigurationDelegate : Bootstrapping Spring Data MongoDB repositories in DEFAULT mode.
2026-12-09 02:00:31.387  INFO 32124 --- [lication.main()] .s.d.r.c.RepositoryConfigurationDelegate : Finished Spring Data repository scanning in 69 ms. Found 1 MongoDB repository interfaces.
2026-12-09 02:00:31.966  INFO 32124 --- [lication.main()] org.mongodb.driver.cluster               : Cluster created with settings {hosts=[127.0.0.1:27017], srvHost=luggage.vxcp1ba.mongodb.net, mode=MULTIPLE, requiredClusterType=REPLICA_SET, serverSelectionTimeout='30000 ms', requiredReplicaSetName='atlas-i7zwe2-shard-0'}
2026-12-09 02:00:31.978  INFO 32124 --- [1ba.mongodb.net] org.mongodb.driver.cluster               : Adding discovered server ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017 to client view of cluster
2026-12-09 02:00:32.017  INFO 32124 --- [1ba.mongodb.net] org.mongodb.driver.cluster               : Adding discovered server ac-iwvztrd-shard-00-02.vxcp1ba.mongodb.net:27017 to client view of cluster
2026-12-09 02:00:32.019  INFO 32124 --- [1ba.mongodb.net] org.mongodb.driver.cluster               : Adding discovered server ac-iwvztrd-shard-00-00.vxcp1ba.mongodb.net:27017 to client view of cluster
2026-12-09 02:00:32.903  INFO 32124 --- [ngodb.net:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:3, serverValue:30518}] to ac-iwvztrd-shard-00-00.vxcp1ba.mongodb.net:27017
2026-12-09 02:00:32.904  INFO 32124 --- [ngodb.net:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:4, serverValue:31300}] to ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017
2026-12-09 02:00:32.904  INFO 32124 --- [ngodb.net:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:6, serverValue:30295}] to ac-iwvztrd-shard-00-02.vxcp1ba.mongodb.net:27017
2026-12-09 02:00:32.904  INFO 32124 --- [ngodb.net:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:2, serverValue:30295}] to ac-iwvztrd-shard-00-02.vxcp1ba.mongodb.net:27017
2026-12-09 02:00:32.904  INFO 32124 --- [ngodb.net:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:5, serverValue:31008}] to ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017
2026-12-09 02:00:32.904  INFO 32124 --- [ngodb.net:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:1, serverValue:30518}] to ac-iwvztrd-shard-00-00.vxcp1ba.mongodb.net:27017
2026-12-09 02:00:32.922  INFO 32124 --- [ngodb.net:27017] org.mongodb.driver.cluster               : Monitor thread successfully connected to server with description ServerDescription{address=ac-iwvztrd-shard-00-02.vxcp1ba.mongodb.net:27017, type=REPLICA_SET_SECONDARY, state=CONNECTED, ok=true, minWireVersion=0, maxWireVersion=25, maxDocumentSize=16777216, logicalSessionTimeoutMinutes=30, roundTripTimeNanos=521620400, setName='atlas-i7zwe2-shard-0', canonicalAddress=ac-iwvztrd-shard-00-02.vxcp1ba.mongodb.net:27017, hosts=[ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017, ac-iwvztrd-shard-00-02.vxcp1ba.mongodb.net:27017, ac-iwvztrd-shard-00-00.vxcp1ba.mongodb.net:27017], passives=[], arbiters=[], primary='ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017', tagSet=TagSet{[Tag{name='availabilityZone', value='eun1-az3'}, Tag{name='cacheState', value='READY'}, Tag{name='diskState', value='READY'}, Tag{name='nodeType', value='ELECTABLE'}, Tag{name='provider', value='AWS'}, Tag{name='region', value='EU_NORTH_1'}, Tag{name='workloadType', value='OPERATIONAL'}]}, electionId=null, setVersion=240, topologyVersion=TopologyVersion{processId=6b16f53549477ce97dcaafec, counter=3}, lastWriteDate=Wed Dec 09 02:00:34 EET 2026, lastUpdateTimeNanos=199092327388000}
2026-12-09 02:00:32.923  INFO 32124 --- [ngodb.net:27017] org.mongodb.driver.cluster               : Monitor thread successfully connected to server with description ServerDescription{address=ac-iwvztrd-shard-00-00.vxcp1ba.mongodb.net:27017, type=REPLICA_SET_SECONDARY, state=CONNECTED, ok=true, minWireVersion=0, maxWireVersion=25, maxDocumentSize=16777216, logicalSessionTimeoutMinutes=30, roundTripTimeNanos=521086500, setName='atlas-i7zwe2-shard-0', canonicalAddress=ac-iwvztrd-shard-00-00.vxcp1ba.mongodb.net:27017, hosts=[ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017, ac-iwvztrd-shard-00-02.vxcp1ba.mongodb.net:27017, ac-iwvztrd-shard-00-00.vxcp1ba.mongodb.net:27017], passives=[], arbiters=[], primary='ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017', tagSet=TagSet{[Tag{name='availabilityZone', value='eun1-az1'}, Tag{name='cacheState', value='READY'}, Tag{name='diskState', value='READY'}, Tag{name='nodeType', value='ELECTABLE'}, Tag{name='provider', value='AWS'}, Tag{name='region', value='EU_NORTH_1'}, Tag{name='workloadType', value='OPERATIONAL'}]}, electionId=null, setVersion=240, topologyVersion=TopologyVersion{processId=6b16f4b7c08e2c9acb3aa67b, counter=4}, lastWriteDate=Wed Dec 09 02:00:34 EET 2026, lastUpdateTimeNanos=199092327451300}
2026-12-09 02:00:32.923  INFO 32124 --- [ngodb.net:27017] org.mongodb.driver.cluster               : Monitor thread successfully connected to server with description ServerDescription{address=ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017, type=REPLICA_SET_PRIMARY, state=CONNECTED, ok=true, minWireVersion=0, maxWireVersion=25, maxDocumentSize=16777216, logicalSessionTimeoutMinutes=30, roundTripTimeNanos=521065800, setName='atlas-i7zwe2-shard-0', canonicalAddress=ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017, hosts=[ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017, ac-iwvztrd-shard-00-02.vxcp1ba.mongodb.net:27017, ac-iwvztrd-shard-00-00.vxcp1ba.mongodb.net:27017], passives=[], arbiters=[], primary='ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017', tagSet=TagSet{[Tag{name='availabilityZone', value='eun1-az2'}, Tag{name='cacheState', value='READY'}, Tag{name='diskState', value='READY'}, Tag{name='nodeType', value='ELECTABLE'}, Tag{name='provider', value='AWS'}, Tag{name='region', value='EU_NORTH_1'}, Tag{name='workloadType', value='OPERATIONAL'}]}, electionId=7fffffff0000000000000140, setVersion=240, topologyVersion=TopologyVersion{processId=6b16f4f68e1e015b453c4c99, counter=6}, lastWriteDate=Wed Dec 09 02:00:34 EET 2026, lastUpdateTimeNanos=199092327256100}
2026-12-09 02:00:32.925  INFO 32124 --- [ngodb.net:27017] org.mongodb.driver.cluster               : Setting max election id to 7fffffff0000000000000140 from replica set primary ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017
2026-12-09 02:00:32.926  INFO 32124 --- [ngodb.net:27017] org.mongodb.driver.cluster               : Setting max set version to 240 from replica set primary ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017
2026-12-09 02:00:32.927  INFO 32124 --- [ngodb.net:27017] org.mongodb.driver.cluster               : Discovered replica set primary ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017
2026-12-09 02:00:32.966  INFO 32124 --- [lication.main()] com.luggage.LuggageApplication           : Started LuggageApplication in 2.85 seconds (JVM running for 6.315)
1. Додати дані розміщення багажу з CSV-файлу
2. Подивитись розміщення багажу
3. Видалити дані розміщення багажу
4. Вихід
Введіть номер команди (1-4): 1
2026-12-09 02:00:33.409  INFO 32124 --- [lication.main()] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:7, serverValue:31267}] to ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017
12 документів з рядками розміщення багажу завантажено з CSV.
1. Додати дані розміщення багажу з CSV-файлу
2. Подивитись розміщення багажу
3. Видалити дані розміщення багажу
4. Вихід
Введіть номер команди (1-4): 2
Знайдено 12 документів розміщення багажу:
LuggageStorage { id="6b189a21ab16fb30235aff89"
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
LuggageStorage { id="6b189a21ab16fb30235aff8a"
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
LuggageStorage { id="6b189a21ab16fb30235aff8b"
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
LuggageStorage { id="6b189a21ab16fb30235aff8c"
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
LuggageStorage { id="6b189a21ab16fb30235aff8d"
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
LuggageStorage { id="6b189a21ab16fb30235aff8e"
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
LuggageStorage { id="6b189a21ab16fb30235aff8f"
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
LuggageStorage { id="6b189a21ab16fb30235aff90"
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
LuggageStorage { id="6b189a21ab16fb30235aff91"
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
LuggageStorage { id="6b189a21ab16fb30235aff92"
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
LuggageStorage { id="6b189a21ab16fb30235aff93"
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
LuggageStorage { id="6b189a21ab16fb30235aff94"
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
2026-12-09 02:00:34.058  INFO 32124 --- [ionShutdownHook] org.mongodb.driver.connection            : Closed connection [connectionId{localValue:7, serverValue:31267}] to ac-iwvztrd-shard-00-01.vxcp1ba.mongodb.net:27017 because the pool has been closed.
```
