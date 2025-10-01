set projectLocation=E:\MySeleniumProjects\POM_HRMS_FrameWorks
cd %projectLocation%
set classpath=%projectLocation%\bin;%projectLocation%\lib\*
java org.testng.TestNG %projectLocation%\testNG.xml