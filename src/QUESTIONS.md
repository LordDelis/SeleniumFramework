QUESTION 1 - why did we set Properties prop to static in the base class before dummyTest2 passed
QUESTION 2 - What is the need of the constructor in loginPage class and actionDriver class. Explain it.
QUESTION 3 - Are the constructors serving the same purpose as dependency injection
QUESTION 4- Investigate why username and password is not typed when LoginPage object was not created in the LoginPageTest
QUESTION 5 - I did this in the base class:
        public static final Logger log = LoggerManager.getLogs(BaseClass.class);
Then did this in the action driver class:
        public static final Logger log = BaseClass.log;
The LoggerManager.getLogs(BaseClass.class) expects a class name which is why BaseClass.class is passed as parameter.
Now by doing public static final Logger log = BaseClass.log in the action driver class, does this mean it is still
the base class name that is passed onto action driver. Note that the getLogs methold needs the class name to log for that class

FURTHER RESEARCH
1. Read up on setting up of log4j2.xml
2. Read up on Logger class