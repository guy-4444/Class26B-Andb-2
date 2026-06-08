//import android.content.SharedPreferences
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.tooling.preview.Preview
//import com.guy.class26b_andb_2.ui.theme.Class26BAndb2Theme
//import androidx.core.content.edit
//
//class temp : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            Class26BAndb2Theme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
//        }
//
//        spTest()
//    }
//
//    /**
//     * Allows editing of this preference instance with a call to [apply][SharedPreferences.Editor.apply]
//     * or [commit][SharedPreferences.Editor.commit] to persist the changes. Default behaviour is
//     * [apply][SharedPreferences.Editor.apply].
//     * [click here][temp.onCreate]
//     *
//     * **bold**
//     * ```
//     * prefs.edit {
//     *     putString("key", value)
//     * }
//     * ```
//     *
//     * To [commit][SharedPreferences.Editor.commit] changes:
//     * ```
//     * prefs.edit(commit = true) {
//     *     putString("key", value)
//     * }
//     * ```
//     */
//    private fun spTest() {
//        val sharedPreferences = getSharedPreferences("SP_file", MODE_PRIVATE)
//
//        val editor = sharedPreferences.edit()
//        editor.putString("name", "Guy")
//        editor.putInt("score", 100)
//        editor.apply()
//
//        sharedPreferences.edit {
//            editor.putString("name", "Guy")
//            editor.putInt("score", 100)
//        }
//
//        sharedPreferences.edit(commit = true) {
//            editor.putString("name", "Guy")
//            editor.putInt("score", 100)
//        }
//
//
//}
//
//
//
//
//
//
//
//
//
//
//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    Class26BAndb2Theme {
//        Greeting("Android")
//    }
//}