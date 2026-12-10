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
import com.uptodo.app.ui.theme.UpColors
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
        Modifier.fillMaxSize().background(UpColors.Bg).alpha(alpha),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Image(painterResource(R.drawable.img_app_logo), null, Modifier.size(width = 95.dp, height = 80.dp))
        Spacer(Modifier.height(20.dp))
        Text("UpTodo", style = UpType.logo, color = Color.White)
    }
}

private data class OnboardingPage(val image: Int, val title: String, val body: String)

private val pages = listOf(
    OnboardingPage(R.drawable.img_onboarding_1_manage_tasks, "Manage your tasks", "You can easily manage all of your daily tasks in UpTodo for free"),
    OnboardingPage(R.drawable.img_onboarding_2_daily_routine, "Create daily routine", "In UpTodo you can create your personalized routine to stay productive"),
    OnboardingPage(R.drawable.img_onboarding_3_organize_tasks, "Organize your tasks", "You can organize your daily tasks by adding your tasks into separate categories"),
)

/** 02–04 Onboarding pager with Skip, Back and Next / Get Started. */
@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    val pager = rememberPagerState { pages.size }
    val scope = rememberCoroutineScope()
    Column(Modifier.fillMaxSize().background(UpColors.Bg).statusBarsPadding().navigationBarsPadding()) {
        Text(
            "SKIP", style = UpType.body, color = UpColors.TextDim,
            modifier = Modifier.padding(start = 24.dp, top = 14.dp).plainClickable(onClick = onFinish).padding(vertical = 8.dp),
        )
        HorizontalPager(pager, Modifier.weight(1f)) { i ->
            val p = pages[i]
            Column(Modifier.fillMaxSize().padding(horizontal = 24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Image(painterResource(p.image), null, Modifier.fillMaxWidth(0.72f))
                }
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    pages.indices.forEach { d ->
                        Box(
                            Modifier.size(width = 26.dp, height = 4.dp).clip(RoundedCornerShape(56.dp))
                                .background(if (d == pager.currentPage) UpColors.Text else UpColors.TextMuted),
                        )
                    }
                }
                Spacer(Modifier.height(50.dp))
                Text(p.title, style = UpType.display, textAlign = TextAlign.Center)
                Spacer(Modifier.height(42.dp))
                Text(p.body, style = UpType.body.copy(lineHeight = 24.sp), textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 14.dp).height(72.dp))
            }
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 24.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                "BACK", style = UpType.body, color = UpColors.TextDim,
                modifier = Modifier
                    .alpha(if (pager.currentPage == 0) 0f else 1f)
                    .plainClickable(enabled = pager.currentPage > 0) { scope.launch { pager.animateScrollToPage(pager.currentPage - 1) } }
                    .padding(vertical = 12.dp),
            )
            Spacer(Modifier.weight(1f))
            val last = pager.currentPage == pages.lastIndex
            PrimaryButton(
                if (last) "GET STARTED" else "NEXT",
                onClick = { if (last) onFinish() else scope.launch { pager.animateScrollToPage(pager.currentPage + 1) } },
                modifier = Modifier.width(if (last) 151.dp else 90.dp),
            )
        }
    }
}

/** 05 Start screen. */
@Composable
fun StartScreen(onLogin: () -> Unit, onRegister: () -> Unit) {
    Column(
        Modifier.fillMaxSize().background(UpColors.Bg).statusBarsPadding().navigationBarsPadding().padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(90.dp))
        Text("Welcome to UpTodo", style = UpType.display, textAlign = TextAlign.Center)
        Spacer(Modifier.height(26.dp))
        Text(
            "Please login to your account or create new account to continue",
            style = UpType.body.copy(lineHeight = 24.sp), textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 20.dp),
        )
        Spacer(Modifier.weight(1f))
        PrimaryButton("LOGIN", onLogin, Modifier.fillMaxWidth())
        Spacer(Modifier.height(28.dp))
        OutlineButton("CREATE ACCOUNT", onRegister, Modifier.fillMaxWidth())
        Spacer(Modifier.height(40.dp))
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
            .background(UpColors.Bg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp),
    ) {
        Spacer(Modifier.height(4.dp))
        BackButton(onBack)
        Spacer(Modifier.height(24.dp))
        Text(title, style = UpType.display)
        Spacer(Modifier.height(40.dp))
        content()
    }
}

@Composable
private fun SocialButtons(verb: String) {
    val context = LocalContext.current
    val notAvailable = { Toast.makeText(context, "$verb with a Google or Apple account isn't available yet. Use a username and password.", Toast.LENGTH_LONG).show() }
    OrDivider(Modifier.padding(vertical = 28.dp))
    OutlineButton("$verb with Google", notAvailable, Modifier.fillMaxWidth(), icon = R.drawable.brand_google)
    Spacer(Modifier.height(20.dp))
    OutlineButton("$verb with Apple", notAvailable, Modifier.fillMaxWidth(), icon = R.drawable.brand_apple)
}

@Composable
private fun FooterLink(prefix: String, link: String, onClick: () -> Unit) {
    Spacer(Modifier.height(28.dp))
    Text(
        buildAnnotatedString {
            withStyle(SpanStyle(color = UpColors.TextMuted)) { append("$prefix ") }
            withStyle(SpanStyle(color = UpColors.Text)) { append(link) }
        },
        style = UpType.caption,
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
        Spacer(Modifier.height(25.dp))
        LabeledField("Password", password, { password = it; error = null }, "Enter your Password", password = true, imeAction = ImeAction.Done, onImeAction = submit)
        error?.let { Text(it, style = UpType.bodySm, color = UpColors.Error, modifier = Modifier.padding(top = 12.dp)) }
        Spacer(Modifier.height(if (error == null) 69.dp else 36.dp))
        PrimaryButton("Login", submit, Modifier.fillMaxWidth(), enabled = canSubmit)
        if (biometrics) {
            Spacer(Modifier.height(16.dp))
            Row(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(4.dp)).clickable { showBiometricPrompt(activity, onBiometricLogin) }.padding(vertical = 8.dp),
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
        Spacer(Modifier.height(25.dp))
        LabeledField("Password", password, { password = it; error = null }, "Enter your Password", password = true)
        Spacer(Modifier.height(25.dp))
        LabeledField("Confirm Password", confirm, { confirm = it; error = null }, "Confirm your Password", password = true, imeAction = ImeAction.Done, onImeAction = submit)
        error?.let { Text(it, style = UpType.bodySm, color = UpColors.Error, modifier = Modifier.padding(top = 12.dp)) }
        Spacer(Modifier.height(if (error == null) 40.dp else 16.dp))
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
