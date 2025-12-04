package testNG;
import org.testng.Reporter;
import org.testng.annotations.Test;
public class DependsOn {
	@Test
	public void createAcc()
	{
		Reporter.log("created",true);
	
	}
	@Test(dependsOnMethods = "createAcc")
	public void editAcc()
	{
		Reporter.log("edited",true);
	
	}
	@Test(dependsOnMethods = {"createAcc","editAcc"})
	public void deleteAcc()
	{
		Reporter.log("deleted",true);
	
	}

}
