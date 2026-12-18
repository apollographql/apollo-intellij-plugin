package com.apollographql.ijplugin.util

import com.intellij.ide.plugins.cl.PluginAwareClassLoader

private object ApolloPlugin

/**
 * The version of this plugin.
 * Note: not using PluginManagerCore.getPlugin(), which is marked as internal since 2026.3.
 */
val apolloPluginVersion: String?
  get() = (ApolloPlugin::class.java.classLoader as? PluginAwareClassLoader)?.pluginDescriptor?.version
