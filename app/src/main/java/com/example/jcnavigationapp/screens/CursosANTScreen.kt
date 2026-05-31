package com.example.jcnavigationapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource

import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jcnavigationapp.R
import com.example.jcnavigationapp.ui.theme.Typography

@Preview(showSystemUi = true)
@Composable
fun PreviewCoursesAntView(){
    CoursesAntView(Modifier.padding(top = 24.dp))
}

@Composable
fun CoursesAntView(modifier: Modifier = Modifier){
    Column(modifier = modifier
        .padding(vertical = dimensionResource(R.dimen.common_paddin_large)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = stringResource(R.string.courses_ant_author),
            style = Typography.titleLarge
        )
        Image(painterResource(
            R.drawable.blocky),
            contentDescription = null,
            modifier = Modifier
                .padding(vertical = dimensionResource(R.dimen.common_padding_default))
        )
    }
}