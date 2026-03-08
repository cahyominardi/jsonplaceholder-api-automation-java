Required tools
- java 21.0.8
- maven 3.9.13
- node v25.8.0
- npm 11.11.0

How to run:
- Open this project using Intellij or visual studio code
- open TestRunner.java file -> source = src/test/java/runner
- Add tag variable inside the CucumberOptions (example: tags = "@Testing")
- open create_post.feature file -> source = src/test/java/features
- Add your tag above the scenario
- Run this command -> mvn test -Dcucumber.filter.tags="@Testing"

Need more additional time to solve this :)