# DN 5.0 Java Full Stack Engineer - Deep Skilling Solutions

Complete solution set for the DN 5.0 Java Full Stack Engineer track. Every hands-on exercise from every
provided source document is solved with working code organized by week and topic. Each module is a
self-contained Maven / Node project you can build and run individually.

## Contents

| Folder | Source docs | What's inside |
|--------|-------------|---------------|
| `Week1_DesignPatterns/`             | Design Patterns.docx (11 ex)              | Singleton, Factory, Builder, Adapter, Decorator, Proxy, Observer, Strategy, Command, MVC, DI |
| `Week1_DataStructuresAlgorithms/`   | Algorithms_Data Structures.docx (7 ex)    | Inventory, Search (linear/binary), Sort (bubble/quick), Employee, Task list, Library, Forecasting |
| `Week1_PLSQL/`                      | PLSQL_Exercises.docx (7 ex)               | Schema + control structures, error handling, procs, functions, triggers, cursors, packages |
| `Week1_TDD_JUnit_Mockito/`          | 6 PDFs                                    | JUnit basic + advanced, Mockito, Spring test, Mock deps - all in one Maven project |
| `Week1_Logging_SLF4J/`               | SL4J logging.pdf                          | SLF4J + Logback with console + file appenders |
| `Week2_SpringCoreMaven/`            | Spring Core_Maven.docx (9 ex)             | Library management (Spring 6 IoC/DI/AOP/annotations) + Spring Boot version |
| `Week2_SpringDataJPA_Hibernate/`    | 4 docs                                    | EmployeeManagementSystem + orm-learn (Country, Department, Employee, Skill, HQL, Criteria) |
| `Week3_SpringREST/`                 | 5 docs                                    | spring-learn: REST + validation + global exception handling + JWT auth |
| `Week4_Microservices/`              | 5 files                                   | Eureka + account + loan + user + order (WebClient) + product + inventory + api-gateway + payment (Resilience4j CB) + oauth-demo |
| `Week5_React/`                      | 19 docs                                   | Single React 18 project consolidating all 19 hands-on with router, context, forms, REST, tests |
| `Week5_Angular/`                    | Angular_HandsOn.pdf (10 ex)               | Student Course Portal (v20 standalone components + NgRx + guards + interceptors + Jasmine tests) |
| `Week6_GIT/`                        | 5 docs                                    | Each hands-on as a runnable shell script (setup, .gitignore, branching, conflict resolution, cleanup) |
| `WEEK7_NOTES.md`                    | -                                         | Reference notes for topics not in source zip (Sonar Cube, CI/CD, Docker, Cloud, Gen AI) |

## Missing source material

The provided `Deepskilling.zip` does NOT contain source docs for these topics, so I've written
reference notes rather than fabricate exercises. See `WEEK7_NOTES.md`:

- Week 4 - Sonar Cube
- Week 6 - CI/CD (Jenkins / GitHub Actions)
- Week 7 - DevOps / Docker / Cloud / Gen AI Fundamentals

If you share the source docs later, matching runnable solutions can be produced the same way.

## Build / Run

Each project has its own `README.md` (or `pom.xml`/`package.json`) with build & run instructions:

- **Java projects**: Maven, Java 17. `mvn spring-boot:run` for Spring Boot modules, `mvn test` for tests.
- **PL/SQL**: run scripts in order in Oracle SQL Developer against a scratch schema.
- **React**: `npm install && npm start`. Bootstrap with `create-react-app` first if the `node_modules`
  folder isn't present.
- **Angular**: `npm install && ng serve`. Bootstrap with `ng new student-course-portal --standalone` if
  the project isn't scaffolded yet.
- **Git**: `bash Week6_GIT/HOL<N>_*.sh` in a scratch directory (they create files).

## Conventions

- Java packages start with `com.deepskilling.*` or `com.cognizant.*` (the latter mirrors the source docs).
- Spring Boot version: 3.3.2. Spring Cloud: 2023.0.3. Angular: v20. React: v18.
- All persistence uses H2 in-memory DB for zero-setup runs. Swap to MySQL/PostgreSQL by editing the
  `application.properties` / `application.yml`.
