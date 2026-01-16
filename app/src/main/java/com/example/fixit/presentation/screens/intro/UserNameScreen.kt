package com.example.fixit.presentation.screens.intro

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.navigation.NavHostController
import com.example.fixit.R
import com.example.fixit.core.constants.ContentDescription
import com.example.fixit.presentation.navigation.NavigationBarItem
import com.example.fixit.ui.theme.BluePrimary
import com.example.fixit.ui.theme.Dimens

@Composable
fun UserNameScreen(
    navController: NavHostController
) {

    var text by remember {
        mutableStateOf("")
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .fillMaxSize()
    ) {
        Text(
            text = stringResource(id = R.string.your_name_screen),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(Dimens.spaceExtraLarge))

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            placeholder = {
                Text(
                    text = stringResource(id = R.string.enter_your_name),
                    style = MaterialTheme.typography.labelMedium
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = Dimens.paddingMedium, end = Dimens.paddingMedium),
            shape = RoundedCornerShape(Dimens.cornerShape),
            label = {
                Text(
                    text = stringResource(id = R.string.name),
                    style = MaterialTheme.typography.labelMedium
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = ContentDescription.PERSON
                )
            },
            textStyle = MaterialTheme.typography.labelMedium,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedTextColor = MaterialTheme.colorScheme.onBackground
            ),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        )

        Spacer(modifier = Modifier.height(Dimens.spaceExtraLarge))

        Button(
            onClick = {
                navController.navigate(NavigationBarItem.ROUTE_HOME)
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = BluePrimary
            ),
            modifier = Modifier
                .height(Dimens.buttonHeight)
                .width(Dimens.buttonWidth)
        ) {
            Text(
                text = stringResource(id = R.string.your_name_screen_button),
                style = MaterialTheme.typography.labelMedium,
                color = Color.White
            )
        }
    }
}