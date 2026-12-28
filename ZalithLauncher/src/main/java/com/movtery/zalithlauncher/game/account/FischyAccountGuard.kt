package com.movtery.zalithlauncher.game.account

fun Account?.isMicrosoftAccount(): Boolean {
    return this != null && this.accountType is AccountType.Microsoft
}

fun guardMicrosoftLaunch(
    currentAccount: Account?,
    onBlockLaunch: (String) -> Unit,
    proceedToLaunch: () -> Unit
) {
    if (!currentAccount.isMicrosoftAccount()) {
        onBlockLaunch("Sign in with a Microsoft account to launch Minecraft in Fischy Launcher.")
        return
    }
    proceedToLaunch()
}
