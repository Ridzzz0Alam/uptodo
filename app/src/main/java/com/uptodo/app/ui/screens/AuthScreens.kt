package com.uptodo.app.ui.screens

import android.widget.Toast
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import com.uptodo.app.R
import com.uptodo.app.ui.components.BackButton
import com.uptodo.app.ui.components.ConfirmDialog
import com.uptodo.app.ui.components.LabeledField
import com.uptodo.app.ui.components.OrDivider
import com.uptodo.app.ui.components.OutlineButton
import com.uptodo.app.ui.components.PrimaryButton
import com.uptodo.app.ui.components.plainClickable
import com.uptodo.app.ui.components.upBackground
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpDimens
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.text.font.FontWeight
import com.uptodo.app.ui.theme.UpType
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/** 01 Intro: logo + "UpTodo", shown briefly at launch. */
@Composable
fun IntroScreen(onDone: () -> Unit) {
    var visible by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(if (visible) 1f else 0f, label = "intro")
    LaunchedEffect(Unit) {
        visible = true
        delay(1200)
        onDone()
    }
    Column(
        Modifier.fillMaxSize().upBackground().alpha(alpha),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Box(
            Modifier.size(96.dp).clip(RoundedCornerShape(28.dp)).background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center,
        ) { Image(painterResource(R.drawable.img_app_logo), null, Modifier.size(width = 60.dp, height = 50.dp), colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color.White)) }
        Spacer(Modifier.height(20.dp))
        Text("UpTodo", style = UpType.logo)
    }
}

/** Onboarding: the kit's "Let's Start" screen. */
@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    Column(
        Modifier.fillMaxSize().upBackground().statusBarsPadding().navigationBarsPadding().padding(horizontal = UpDimens.ScreenX),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(Modifier.weight(1f).fillMaxWidth().padding(top = 24.dp), contentAlignment = Alignment.Center) {
            Image(painterResource(R.drawable.img_kit_onboarding), null, Modifier.fillMaxWidth(0.82f))
        }
        Spacer(Modifier.height(24.dp))
        Text("Task Management &\nTo-Do List", style = UpType.display, textAlign = TextAlign.Center)
        Spacer(Modifier.height(20.dp))
        Text(
            "This productive tool is designed to help you better manage your tasks conveniently!",
            style = UpType.body.copy(lineHeight = 20.sp), color = UpColors.TextMuted, textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 18.dp),
        )
        Spacer(Modifier.height(36.dp))
        PrimaryButton("Let’s Start", onFinish, Modifier.fillMaxWidth(), trailingIcon = R.drawable.ic_kit_arrow_right)
        Spacer(Modifier.height(32.dp))
    }
}

/** 05 Start screen. */
@Composable
fun StartScreen(onLogin: () -> Unit, onRegister: () -> Unit) {
    Column(
        Modifier.fillMaxSize().upBackground().statusBarsPadding().navigationBarsPadding().padding(horizontal = UpDimens.ScreenX),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.weight(1f))
        Box(
            Modifier.size(80.dp).clip(RoundedCornerShape(24.dp)).background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center,
        ) { Image(painterResource(R.drawable.img_app_logo), null, Modifier.size(width = 50.dp, height = 42.dp), colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color.White)) }
        Spacer(Modifier.height(28.dp))
        Text("Welcome to UpTodo", style = UpType.display, textAlign = TextAlign.Center)
        Spacer(Modifier.height(14.dp))
        Text(
            "Please login to your account or create new account to continue",
            style = UpType.body.copy(lineHeight = 20.sp), color = UpColors.TextMuted, textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 20.dp),
        )
        Spacer(Modifier.weight(1.2f))
        PrimaryButton("Login", onLogin, Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        OutlineButton("Create Account", onRegister, Modifier.fillMaxWidth())
        Spacer(Modifier.height(32.dp))
    }
}

private fun canUseBiometrics(activity: FragmentActivity): Boolean =
    BiometricManager.from(activity).canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_WEAK) == BiometricManager.BIOMETRIC_SUCCESS

private fun showBiometricPrompt(activity: FragmentActivity, onSuccess: () -> Unit) {
    val prompt = BiometricPrompt(
        activity,
        ContextCompat.getMainExecutor(activity),
        object : BiometricPrompt.AuthenticationCallback() {
            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) = onSuccess()
        },
    )
    prompt.authenticate(
        BiometricPrompt.PromptInfo.Builder()
            .setTitle("Login to UpTodo")
            .setSubtitle("Please hold your finger at the fingerprint scanner to verify your identity")
            .setNegativeButtonText("Use Password")
            .setAllowedAuthenticators(BiometricManager.Authenticators.BIOMETRIC_WEAK)
            .build(),
    )
}

@Composable
private fun AuthScaffold(title: String, onBack: () -> Unit, content: @Composable () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .upBackground()
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = UpDimens.ScreenX),
    ) {
        Spacer(Modifier.height(8.dp))
        BackButton(onBack, Modifier.offset(x = (-8).dp))
        Spacer(Modifier.height(20.dp))
        Text(title, style = UpType.display)
        Spacer(Modifier.height(8.dp))
        Text(
            if (title == "Login") "Welcome back! Sign in to see your tasks." else "Create an account to start organising your day.",
            style = UpType.body, color = UpColors.TextMuted,
        )
        Spacer(Modifier.height(32.dp))
        content()
    }
}

@Composable
private fun SocialButtons(verb: String) {
    val context = LocalContext.current
    val notAvailable = { Toast.makeText(context, "$verb with a Google or Apple account isn't available yet. Use a username and password.", Toast.LENGTH_LONG).show() }
    OrDivider(Modifier.padding(vertical = 24.dp))
    OutlineButton("$verb with Google", notAvailable, Modifier.fillMaxWidth(), icon = R.drawable.brand_google)
    Spacer(Modifier.height(16.dp))
    OutlineButton("$verb with Apple", notAvailable, Modifier.fillMaxWidth(), icon = R.drawable.brand_apple)
}

@Composable
private fun FooterLink(prefix: String, link: String, onClick: () -> Unit) {
    Spacer(Modifier.height(28.dp))
    Text(
        buildAnnotatedString {
            withStyle(SpanStyle(color = UpColors.TextMuted)) { append("$prefix ") }
            withStyle(SpanStyle(color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)) { append(link) }
        },
        style = UpType.bodySm,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth().plainClickable(onClick = onClick).padding(vertical = 8.dp),
    )
    Spacer(Modifier.height(16.dp))
}

/** 06–10 Login, with optional fingerprint login for an existing account. */
@Composable
fun LoginScreen(
    hasAccount: Boolean,
    onBack: () -> Unit,
    onLogin: suspend (String, String) -> String?,
    onBiometricLogin: () -> Unit,
    onRegister: () -> Unit,
) {
    var username by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    val activity = LocalContext.current as FragmentActivity
    val biometrics = remember { hasAccount && canUseBiometrics(activity) }
    val canSubmit = username.isNotBlank() && password.isNotEmpty()
    val submit: () -> Unit = {
        if (canSubmit) scope.launch { error = onLogin(username, password) }
    }

    AuthScaffold("Login", onBack) {
        LabeledField("Username", username, { username = it; error = null }, "Enter your Username")
        Spacer(Modifier.height(16.dp))
        LabeledField("Password", password, { password = it; error = null }, "Enter your Password", password = true, imeAction = ImeAction.Done, onImeAction = submit)
        error?.let { Text(it, style = UpType.bodySm, color = UpColors.Error, modifier = Modifier.padding(top = 12.dp)) }
        Spacer(Modifier.height(if (error == null) 40.dp else 24.dp))
        PrimaryButton("Login", submit, Modifier.fillMaxWidth(), enabled = canSubmit)
        if (biometrics) {
            Spacer(Modifier.height(16.dp))
            Row(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(15.dp)).clickable { showBiometricPrompt(activity, onBiometricLogin) }.padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Image(painterResource(R.drawable.img_fingerprint), null, Modifier.size(28.dp))
                Spacer(Modifier.width(10.dp))
                Text("Login with fingerprint", style = UpType.body, color = MaterialTheme.colorScheme.primary)
            }
        }
        SocialButtons("Login")
        FooterLink("Don’t have an account?", "Register", onRegister)
    }
}

/** 11–14 Register. */
@Composable
fun RegisterScreen(hasAccount: Boolean, onBack: () -> Unit, onRegister: (String, String) -> Unit, onLogin: () -> Unit) {
    var username by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirm by rememberSaveable { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var confirmReplace by remember { mutableStateOf(false) }
    val canSubmit = username.isNotBlank() && password.isNotEmpty() && confirm.isNotEmpty()
    val submit: () -> Unit = {
        error = when {
            !canSubmit -> null
            username.trim().length < 3 -> "Username must be at least 3 characters."
            password.length < 6 -> "Password must be at least 6 characters."
            password != confirm -> "Passwords don’t match."
            else -> null
        }
        if (canSubmit && error == null) {
            if (hasAccount) confirmReplace = true else onRegister(username, password)
        }
    }

    AuthScaffold("Register", onBack) {
        LabeledField("Username", username, { username = it; error = null }, "Enter your Username")
        Spacer(Modifier.height(16.dp))
        LabeledField("Password", password, { password = it; error = null }, "Enter your Password", password = true)
        Spacer(Modifier.height(16.dp))
        LabeledField("Confirm Password", confirm, { confirm = it; error = null }, "Confirm your Password", password = true, imeAction = ImeAction.Done, onImeAction = submit)
        error?.let { Text(it, style = UpType.bodySm, color = UpColors.Error, modifier = Modifier.padding(top = 12.dp)) }
        Spacer(Modifier.height(if (error == null) 32.dp else 16.dp))
        PrimaryButton("Register", submit, Modifier.fillMaxWidth(), enabled = canSubmit)
        SocialButtons("Register")
        FooterLink("Already have an account?", "Login", onLogin)
    }

    if (confirmReplace) {
        ConfirmDialog(
            "Replace account",
            "This phone already has an UpTodo account. Registering replaces its username and password. Your tasks are kept.",
            "Register",
            onDismiss = { confirmReplace = false },
            onConfirm = { confirmReplace = false; onRegister(username, password) },
        )
    }
}
