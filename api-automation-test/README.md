# API Automation Test

API automation project for https://api.rizqifauzan.com using Java, Gradle, JUnit 4 and Rest Assured.

## Structure
- `requests`: classes that send API calls (AuthRequest, StudentRequest)
- `utilities`: Config, JsonDataReader, TestDataGenerator
- `tests`: AuthTest, StudentTest, TestRunner
- `testdata`: users.json

## Run all tests
.\gradlew.bat clean :lib:test

## HTML report
lib/build/reports/tests/test/index.html