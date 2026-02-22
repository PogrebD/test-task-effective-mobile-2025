package com.pogreb.authorization.presentation.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pogreb.design.R
import com.pogreb.design.theme.AppTheme
import com.pogreb.design.theme.button
import com.pogreb.design.theme.buttonSmall
import com.pogreb.design.theme.headline

private val vkButtonBackground = Color(0xFF2683ED)
private val okButtonBackgroundLight = Color(0xFFF98509)
private val okButtonBackgroundDark = Color(0xFFF95D00)
private val LightGray = Color(0xFF32333A)

@Composable
internal fun AuthorizationContent(
    modifier: Modifier = Modifier,
    email: String,
    password: String,
    buttonEnabled: Boolean,
    onEmailValueChange: (String) -> Unit,
    onPasswordValueChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onVKLoginClick: () -> Unit,
    onOKLoginClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .padding(horizontal = 16.dp)
            .padding(bottom = 64.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        MainTitle()

        EmailInput(
            email = email,
            onEmailValueChange = onEmailValueChange,
        )

        PasswordInput(
            password = password,
            onPasswordValueChange = onPasswordValueChange,
        )

        LoginButton(
            onLoginClick = onLoginClick,
            buttonEnabled = buttonEnabled,
        )

        LoginOptions()

        HorizontalDivider(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 32.dp),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outline,
        )

        SocialMediaLogin(
            onVKLoginClick = onVKLoginClick,
            onOKLoginClick = onOKLoginClick,
        )
    }
}

@Composable
private fun MainTitle() {
    Text(
        text = stringResource(R.string.title_login),
        modifier = Modifier
            .padding(bottom = 28.dp),
        color = MaterialTheme.colorScheme.onBackground,
        style = MaterialTheme.typography.headline,
    )
}

@Composable
private fun EmailInput(
    email: String,
    onEmailValueChange: (String) -> Unit,
) {
    TitledInput(
        modifier = Modifier
            .padding(bottom = 8.dp),
        title = stringResource(R.string.title_email),
        text = email,
        hint = stringResource(R.string.hint_example_gmail_com),
        onValueChange = onEmailValueChange,
    )
}

@Composable
private fun PasswordInput(
    password: String,
    onPasswordValueChange: (String) -> Unit,
) {
    TitledInput(
        title = stringResource(R.string.title_password),
        text = password,
        hint = stringResource(R.string.hint_password),
        onValueChange = onPasswordValueChange,
    )
}

@Composable
private fun TitledInput(
    modifier: Modifier = Modifier,
    title: String,
    text: String,
    hint: String,
    onValueChange: (String) -> Unit,
) {
    Column(
        modifier = modifier,
    ) {
        Text(
            text = title,
            modifier = Modifier
                .padding(bottom = 8.dp),
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.titleMedium,
        )

        CommonTextField(
            text = text,
            hint = hint,
            onValueChange = onValueChange,
        )
    }
}

@Composable
private fun LoginButton(
    buttonEnabled: Boolean,
    onLoginClick: () -> Unit,
) {
    Button(
        onClick = onLoginClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp, bottom = 16.dp),
        contentPadding = PaddingValues(vertical = 14.dp, horizontal = 20.dp),
        enabled = buttonEnabled,
    ) {
        Text(
            text = stringResource(R.string.label_login),
            color = MaterialTheme.colorScheme.onPrimary,
            style = MaterialTheme.typography.button,
        )
    }
}

@Composable
fun LoginOptions() {
    Column(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        val registrationText: AnnotatedString = buildAnnotatedString {
            append(stringResource(R.string.body_registration_one))
            withLink(
                LinkAnnotation.Clickable(
                    tag = stringResource(R.string.tag_registration),
                    styles = TextLinkStyles(
                        style = SpanStyle(
                            color = MaterialTheme.colorScheme.primary,
                        ),
                    ),
                    linkInteractionListener = { },
                )
            ) {
                append(stringResource(R.string.body_registration_two))
            }
        }

        val forgotPasswordText: AnnotatedString = buildAnnotatedString {
            withLink(
                LinkAnnotation.Clickable(
                    tag = stringResource(R.string.tag_password),
                    styles = TextLinkStyles(
                        style = SpanStyle(
                            color = MaterialTheme.colorScheme.primary,
                        ),
                    ),
                    linkInteractionListener = { },
                )
            ) {
                append(stringResource(R.string.label_forgot_password))
            }
        }

        Text(
            text = registrationText,
            color = MaterialTheme.colorScheme.onPrimary,
            style = MaterialTheme.typography.buttonSmall,
        )

        Text(
            text = forgotPasswordText,
            color = MaterialTheme.colorScheme.onPrimary,
            style = MaterialTheme.typography.buttonSmall,
        )
    }
}

@Composable
private fun SocialMediaLogin(
    modifier: Modifier = Modifier,
    onVKLoginClick: () -> Unit,
    onOKLoginClick: () -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Button(
            onClick = onVKLoginClick,
            modifier = Modifier
                .height(40.dp)
                .weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = vkButtonBackground,
            ),
        ) {
            Icon(
                painter = painterResource(R.drawable.vk),
                contentDescription = stringResource(R.string.content_description_vk_navigation),
            )
        }

        Button(
            onClick = onOKLoginClick,
            modifier = Modifier
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            okButtonBackgroundLight,
                            okButtonBackgroundDark,
                        ),
                    ),
                    shape = ButtonDefaults.shape
                )
                .height(40.dp)
                .weight(1f),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        ) {
            Icon(
                painter = painterResource(R.drawable.ok),
                contentDescription = stringResource(R.string.content_description_ok_navigation),
            )
        }
    }
}

@Composable
private fun CommonTextField(
    text: String,
    hint: String,
    onValueChange: (String) -> Unit,
) {
    TextField(
        value = text,
        onValueChange = onValueChange,
        modifier = Modifier
            .fillMaxWidth(),
        placeholder = {
            Text(
                text = hint,
                style = MaterialTheme.typography.button,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
            )
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Done,
        ),
        shape = ShapeDefaults.ExtraLarge,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            errorIndicatorColor = Color.Transparent,
            unfocusedContainerColor = LightGray,
        )
    )
}

@Preview(
    showBackground = true,
    backgroundColor = 0xFF151515
)
@Composable
private fun PreviewAuthorizationContent() {
    AppTheme {
        AuthorizationContent(
            email = "",
            password = "",
            onEmailValueChange = {},
            onPasswordValueChange = {},
            onLoginClick = {},
            onVKLoginClick = {},
            onOKLoginClick = {},
            buttonEnabled = false,
        )
    }
}