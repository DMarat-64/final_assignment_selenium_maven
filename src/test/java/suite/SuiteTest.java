package suite;

import org.junit.platform.suite.api.*;
import ui.CreatingNotesInBDTest;

@Suite
@SelectPackages("ui")
//@SelectClasses(CreatingNotesInBDTest.class)
@IncludeTags("Негативный")
public class SuiteTest {
}
