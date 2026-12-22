package vn.edu.vhu.ltdd.a11dialog;
import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import org.junit.Test;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.openActionBarOverflowOrOptionsMenu;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.junit.Assert.*;
public class FunctionalTest {
 @Test public void addValidateDeleteUndo() {
  try(ActivityScenario<MainActivity> s=ActivityScenario.launch(MainActivity.class)) {
   onView(withId(R.id.action_them)).perform(click());
   onView(withText(R.string.luu)).perform(click());
   onView(withId(R.id.edtTen)).check(matches(hasErrorText("Chưa nhập tên món")));
   onView(withId(R.id.edtTen)).perform(replaceText("Mon test"),closeSoftKeyboard());
   onView(withId(R.id.edtGia)).perform(replaceText("10000"),closeSoftKeyboard());
   onView(withText(R.string.luu)).perform(click());
   s.onActivity(a->assertEquals(5,((android.widget.ListView)a.findViewById(R.id.lvMonAn)).getCount()));
   s.recreate();
   s.onActivity(a->assertEquals(5,((android.widget.ListView)a.findViewById(R.id.lvMonAn)).getCount()));
   onData(anything()).inAdapterView(withId(R.id.lvMonAn)).atPosition(0).perform(longClick());
   onView(withText(R.string.xoa)).perform(click());
   onView(withId(android.R.id.button1)).perform(click());
   s.onActivity(a->assertEquals(4,((android.widget.ListView)a.findViewById(R.id.lvMonAn)).getCount()));
   onView(withText(R.string.hoan_tac)).perform(click());
   s.onActivity(a->assertEquals(5,((android.widget.ListView)a.findViewById(R.id.lvMonAn)).getCount()));
  }
 }
}
