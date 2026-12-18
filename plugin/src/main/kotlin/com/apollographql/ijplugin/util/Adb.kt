package com.apollographql.ijplugin.util

import com.android.adblib.DeviceSelector
import com.android.adblib.shellAsText
import com.android.ddmlib.IDevice
import com.android.tools.idea.adblib.AdbLibApplicationService
import kotlinx.coroutines.runBlocking

class AdbShellCommandResult(
    val output: List<String>,
    val isError: Boolean,
)

// Note: not using com.android.tools.idea.adb.AdbShellCommandsUtil, as its API changed in 2026.3 (IDevice -> ConnectedDevice)
fun IDevice.executeShellCommand(command: String): AdbShellCommandResult {
  logd("Executing adb shell command: '$command'")
  val shellOutput = runBlocking {
    AdbLibApplicationService.instance.session.deviceServices.shellAsText(DeviceSelector.fromSerialNumber(serialNumber), command)
  }
  val result = AdbShellCommandResult(
      output = (shellOutput.stdout + shellOutput.stderr).lines().dropLastWhile { it.isEmpty() },
      isError = shellOutput.exitCode != 0,
  )
  logd("adb shell command result: isError=${result.isError}, output=${result.output.joinToString("\n")}")
  return result
}

fun IDevice.executeShellCommandCatching(command: String): Result<AdbShellCommandResult> = runCatching {
  executeShellCommand(command)
}
