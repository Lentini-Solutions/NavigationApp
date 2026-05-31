package com.example.jcnavigationapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.jcnavigationapp.R
import com.example.jcnavigationapp.ui.theme.Blue100
import com.example.jcnavigationapp.ui.theme.Pink100
import com.example.jcnavigationapp.ui.theme.Typography

@Composable
fun AccountView(modifier: Modifier = Modifier){
    Column(modifier = modifier
        .fillMaxSize()
        .background(Blue100),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.nav_account),
            style = Typography.titleLarge,
            modifier = modifier.padding(dimensionResource(R.dimen.common_padding_default))
        )
        CoursesAntView()
    }
}