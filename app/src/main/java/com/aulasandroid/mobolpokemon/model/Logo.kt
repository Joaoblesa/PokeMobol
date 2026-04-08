package com.aulasandroid.mobolpokemon.model

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.aulasandroid.mobolpokemon.R

@Composable
fun Logo(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.pokebola),
        contentDescription = "imc logo",
        modifier = Modifier
            .size(60.dp)
            .padding(0.dp, 10.dp)

    )
}