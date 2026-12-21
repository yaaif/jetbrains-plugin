package ai.yaaif.jetbrains

import com.intellij.ide.BrowserUtil
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.ide.CopyPasteManager
import java.awt.datatransfer.StringSelection

class ConfigureMcpBridgeAction : AnAction() {
  override fun actionPerformed(event: AnActionEvent) {
    val entry = requireNotNull(javaClass.getResource("/mcp-entry.json")).readText()
    CopyPasteManager.getInstance().setContents(StringSelection(entry))
    BrowserUtil.browse("https://www.jetbrains.com/help/idea/mcp-server.html")
    showHandoffNotification(
      "YAAIF MCP configuration was copied. Add it in JetBrains AI Assistant settings, then reopen the assistant.",
      com.intellij.notification.NotificationType.INFORMATION,
    )
  }
}
