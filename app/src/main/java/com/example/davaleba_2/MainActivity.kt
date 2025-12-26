package com.example.dav_2

import com.example.dav_2.R

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Your colors come right after the imports
val CoffeeBrown = Color(0xFFC67C4E)
val DarkGrey = Color(0xFF2F2D2C)
val LightGrey = Color(0xFF9B9B9B)
val ExtraLightGrey = Color(0xFFF2F2F2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoffeeAppTheme {
                CoffeeAppNavigation()
            }
        }
    }
}

// 2. NAVIGATION LOGIC
@Composable
fun CoffeeAppNavigation() {
    // This variable tracks which screen to show
    var currentScreen by remember { mutableStateOf("onboarding") }

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        when (currentScreen) {
            "onboarding" -> OnboardingScreen(onGetStarted = { currentScreen = "detail" })
            "detail" -> DetailScreen(
                onBack = { currentScreen = "onboarding" },
                onBuyNow = { currentScreen = "order" }
            )
            "order" -> OrderScreen(onBack = { currentScreen = "detail" })
        }
    }
}

// --- SCREEN 1: ONBOARDING ---
@Composable
fun OnboardingScreen(onGetStarted: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        Image(
            painter = painterResource(id = R.drawable.coffee_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().fillMaxHeight(0.7f).align(Alignment.TopCenter),
            contentScale = ContentScale.Crop
        )
        Box(modifier = Modifier.fillMaxSize().background(
            Brush.verticalGradient(listOf(Color.Transparent, Color.Black), startY = 600f)
        ))
        Column(
            modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter).padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Fall in Love with Coffee in Blissful Delight!", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, lineHeight = 42.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Welcome to our cozy coffee corner, where every cup is a delightful for you.", color = LightGrey, textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = onGetStarted,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CoffeeBrown),
                shape = RoundedCornerShape(16.dp)
            ) { Text("Get Started", fontSize = 16.sp, fontWeight = FontWeight.Bold) }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// --- SCREEN 2: DETAIL ---
@Composable
fun DetailScreen(onBack: () -> Unit, onBuyNow: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp).verticalScroll(rememberScrollState())) {
        Spacer(modifier = Modifier.height(48.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBackIosNew, null) }
            Text("Detail", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            IconButton(onClick = {}) { Icon(Icons.Default.FavoriteBorder, null) }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Card(shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth().height(220.dp)) {
            Image(painter = painterResource(id = R.drawable.latte_art), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Caffe Mocha", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Ice/Hot", color = LightGrey)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Star, null, tint = Color(0xFFFBBE21))
            Text(" 4.8 ", fontWeight = FontWeight.Bold)
            Text("(230)", color = LightGrey)
        }
        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))
        Text("Description", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("A caffe mocha is based on espresso and hot milk but with added chocolate flavoring...", color = LightGrey)
        Spacer(modifier = Modifier.height(24.dp))
        Text("Size", fontWeight = FontWeight.Bold)
        Row(Modifier.fillMaxWidth().padding(top = 12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.weight(1f).height(45.dp).border(1.dp, LightGrey, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) { Text("S") }
            Box(Modifier.weight(1f).height(45.dp).background(Color(0xFFFFF5EE), RoundedCornerShape(12.dp)).border(1.dp, CoffeeBrown, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) { Text("M", color = CoffeeBrown) }
            Box(Modifier.weight(1f).height(45.dp).border(1.dp, LightGrey, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) { Text("L") }
        }
        Spacer(modifier = Modifier.height(32.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text("Price", color = LightGrey)
                Text("$ 4.53", color = CoffeeBrown, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.weight(1f))
            Button(onClick = onBuyNow, modifier = Modifier.width(200.dp).height(56.dp), colors = ButtonDefaults.buttonColors(containerColor = CoffeeBrown), shape = RoundedCornerShape(16.dp)) {
                Text("Buy Now")
            }
        }
        Spacer(modifier = Modifier.height(32.dp))
    }
}

// --- SCREEN 3: ORDER ---
@Composable
fun OrderScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp)) {
        Spacer(modifier = Modifier.height(48.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBackIosNew, null) }
            Text("Order", modifier = Modifier.weight(1f), textAlign = TextAlign.Center, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(48.dp))
        }
        Spacer(modifier = Modifier.height(24.dp))
        // Simplified Deliver/Pick Up
        Row(modifier = Modifier.fillMaxWidth().background(ExtraLightGrey, RoundedCornerShape(12.dp)).padding(4.dp)) {
            Button(onClick = {}, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = CoffeeBrown), shape = RoundedCornerShape(10.dp)) { Text("Deliver") }
            Button(onClick = {}, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)) { Text("Pick Up", color = Color.Black) }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text("Delivery Address", fontWeight = FontWeight.Bold)
        Text("Jl. Kpg Sutoyo", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
        Text("Kpg. Sutoyo No. 620, Bilzen, Tanjungbalai.", color = LightGrey, fontSize = 12.sp)
        Spacer(modifier = Modifier.height(24.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(24.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Card(Modifier.size(54.dp), shape = RoundedCornerShape(12.dp)) {
                Image(painter = painterResource(id = R.drawable.latte_art), contentDescription = null, contentScale = ContentScale.Crop)
            }
            Column(Modifier.padding(start = 12.dp)) {
                Text("Caffe Mocha", fontWeight = FontWeight.Bold)
                Text("Deep Foam", color = LightGrey, fontSize = 12.sp)
            }
            Spacer(modifier = Modifier.weight(1f))
            Icon(Icons.Default.RemoveCircleOutline, null)
            Text(" 1 ")
            Icon(Icons.Default.AddCircleOutline, null)
        }
        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = {}, modifier = Modifier.fillMaxWidth().height(56.dp).padding(bottom = 16.dp), colors = ButtonDefaults.buttonColors(containerColor = CoffeeBrown), shape = RoundedCornerShape(16.dp)) {
            Text("Order")
        }
    }
}

@Composable
fun CoffeeAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(content = content)
}