package com.example.myartspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.VisibleForTesting
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myartspace.ui.theme.MyArtSpaceTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyArtSpaceTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ArtSpace()
                }
//            }
        }
    }
}

//@VisibleForTesting
@Composable
fun ArtSpace(){
    var pageNumber by remember { mutableStateOf(1) }

    fun nextPage(){
        pageNumber++
    }
    fun previousPage(){
        pageNumber--
    }

    when (pageNumber){
        1 -> {
            ArtSpaceUI(
                painterResourceId = R.drawable._0251011_160020,
                nameStringResourceId = R.string.japanese_cuisine_at_kl,
                dateStringResourceId = R.string.japanese_cuisine_at_kl_date,
                enablePreviousButton = false,
                enableNextButton = true,
                onClickPrevious = { previousPage() },
                onClickNext = { nextPage() },
            )
        }
        2 -> {
            ArtSpaceUI(
                painterResourceId = R.drawable._0251012_154411,
                nameStringResourceId = R.string.in_flight_meal,
                dateStringResourceId = R.string.in_flight_meal_date,
                enablePreviousButton = true,
                enableNextButton = true,
                onClickPrevious = { previousPage() },
                onClickNext = { nextPage() },
            )
        }
        3 -> {
            ArtSpaceUI(
                painterResourceId = R.drawable._0251012_173042,
                nameStringResourceId = R.string.flying_with_MH,
                dateStringResourceId = R.string.flying_with_MH_date,
                enablePreviousButton = true,
                enableNextButton = false,
                onClickPrevious = { previousPage() },
                onClickNext = { nextPage() },

            )
        }
    }
}

@Composable
fun ArtSpaceUI(
    painterResourceId : Int,
    nameStringResourceId : Int,
    dateStringResourceId : Int,
    onClickPrevious : () -> Unit,
    onClickNext : () -> Unit,
    enablePreviousButton : Boolean,
    enableNextButton : Boolean,
){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
    ) {
        Image(
            contentDescription = null,
            painter = painterResource(painterResourceId),
            modifier = Modifier
                //.rotate(90f)
                .padding(48.dp)
        )
        Text(stringResource(nameStringResourceId))
        Text(stringResource(dateStringResourceId))
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp)
        ) {
            Button(
                onClick = onClickPrevious,
                enabled = enablePreviousButton,
                modifier = Modifier.weight(1f)
            ) {
                Text("Previous")
            }
            Button(
                onClick = onClickNext,
                enabled = enableNextButton,
                modifier = Modifier.weight(1f)
            ) {
                Text("Next")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    MyArtSpaceTheme {
        ArtSpace()
    }
}