package org.example.tests;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        AuthTest.class,
        StudentTest.class
})
public class TestRunner {
}