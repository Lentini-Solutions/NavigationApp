package com.example.jcnavigationapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.AppRegistration
import androidx.compose.material.icons.filled.PeopleAlt
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.jcnavigationapp.R
import com.example.jcnavigationapp.ui.theme.Typography

@Composable
fun LoginView(modifier: Modifier = Modifier){

    var email by remember { mutableStateOf("eve.holt@reqres.in") }
    var password by remember { mutableStateOf("cityslicka") }
    var switchValue by remember { mutableStateOf(false) }

    Box(modifier) {
        Column(Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.common_padding_default)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = stringResource(R.string.app_name),
                style = Typography.headlineSmall
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier
                    .padding(top = dimensionResource(R.dimen.common_padding_min))
                    .fillMaxWidth(),
                label = {
                    Text(text = stringResource(R.string.hint_email_name))
                }
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier
                    .padding(top = dimensionResource(R.dimen.common_padding_min))
                    .fillMaxWidth(),
                label = {
                    Text(text = stringResource(R.string.hint_password_name))
                }
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                Switch(
                    checked = switchValue,
                    onCheckedChange = { switchValue = it },
                    thumbContent = {
                        Icon(
                            Icons.Default.Repeat,
                            contentDescription = null,
                            modifier = Modifier.size(SwitchDefaults.IconSize)
                        )
                    },
                    modifier = modifier.padding(top = dimensionResource(R.dimen.common_padding_none))
                )
                Text(
                    text = if(switchValue) "INICIAR SESION" else "REGISTRAR",
                    modifier = Modifier
                        .padding(start = dimensionResource(R.dimen.common_padding_min))
                        .padding(top = dimensionResource(R.dimen.common_padding_normal_default)),
                    style = Typography.labelLarge
                )
            }


            Button(
                onClick= {  },
                modifier = Modifier
                    .padding(top = dimensionResource(R.dimen.common_padding_default))
                    .fillMaxWidth(),
            ) {
                Text(
                    text = if(switchValue)
                        stringResource(R.string.hint_name_button_login)
                    else
                        stringResource(R.string.hint_name_button_register),

                    modifier = Modifier
                        .padding(end = dimensionResource(R.dimen.common_padding_min))
                )
                Icon(
                    if(switchValue)
                        Icons.AutoMirrored.Filled.Login
                    else Icons.Default.AppRegistration,
                    contentDescription = null)
            }

            Spacer(Modifier.weight(1f))
            Button(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = dimensionResource(R.dimen.common_padding_default))
            ) {
                Text(
                    text = stringResource(R.string.users_title_window),
                    modifier = Modifier.padding(end = dimensionResource(R.dimen.common_padding_min))
                )
                Icon(Icons.Default.PeopleAlt, contentDescription = null)
            }
        }
    }







}