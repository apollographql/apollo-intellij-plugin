package com.intellij.lang.jsgraphql.ide.injection

import com.intellij.json.JsonFileType
import com.intellij.lang.jsgraphql.GraphQLFileType
import com.intellij.openapi.fileTypes.FileType
import com.intellij.openapi.fileTypes.FileTypeManager

private class GraphQLDefaultFileTypeContributor : GraphQLFileTypeContributor {
  override fun getFileTypes(): Collection<FileType> {
    return setOfNotNull(
      GraphQLFileType.INSTANCE,
      JsonFileType.INSTANCE,
      // HtmlFileType was moved out of the platform core into the XML plugin in 2026.3: look it up by name
      FileTypeManager.getInstance().findFileTypeByName("HTML"),
    )
  }
}
