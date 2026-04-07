package com.example.bookish

import android.graphics.Color.blue
import android.os.Build
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bookish.ui.theme.BookishTheme
import org.intellij.lang.annotations.JdkConstants

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue


class MainActivity : ComponentActivity() {// stvara glavni ekran i aktivnost
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() //od pocetka do kraja ekran
        setContent {
            BookishTheme {//tematika za fontove stilove ui
                Surface(modifier = Modifier.fillMaxSize()) {//koristi se cijeli ekran za UI
                    BookishAppLayout()//glavna funkcija koja kreira ui
                }
            }
        }
    }
}

@Composable
fun BookishAppLayout() {
    var title by remember {mutableStateOf("")} //za unos teksta //pamti se vrijednost i automatski updatea
    var result by remember {mutableStateOf("")} //za rezultat kad se klikne dugme
    Column(
        modifier = Modifier.statusBarsPadding() //da ne ide status bar ispod
            .padding(horizontal = 40.dp, vertical = 10.dp) //sa strana razmaci
            .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally //svi elementi centrirani
    ) {
        EditNameField(
            value = title,//pokaze tekst koji upisujemo
            onValueChange = { title = it }, //kada se updatea tekst automatski ga promijeni
            modifier = Modifier
                .padding(bottom = 32.dp)
                .fillMaxWidth()//zauzima cijelu sirinu i padding napravljen da bude razmaka dole
        )
        Button(
            onClick = { result = title } //vrijednost iz naslova ide u rezultat
        )
        {
            Text("Change")//text koji pise na dugmetu
        }
        Text( //labela ispod
            text = "My favorite book is: ",
            fontSize = 20.sp,
            modifier = Modifier.padding(8.dp).align(alignment = Alignment.Start),
            textAlign = TextAlign.Center,
        )
        Text( //ispisuje se ispod ono sto je uneseno u text fieldu
            text = result,
            fontSize = 30.sp,
            lineHeight = 30.sp,
            color = Color.Blue,
            modifier = Modifier.padding(8.dp),
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
fun EditNameField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        label = { Text("Book title")},
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun BookishPreview() {
    BookishTheme {
        BookishAppLayout()
    }
}