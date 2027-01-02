plugins {
  kotlin("jvm") version "2.1.10"
  id("org.jetbrains.intellij.platform") version "2.5.0"
}

group = "ai.yaaif"
version = "1.7.1"

repositories {
  mavenCentral()
  intellijPlatform { defaultRepositories() }
}

dependencies {
  intellijPlatform {
    intellijIdeaCommunity("2024.3.5")
    pluginVerifier()
    zipSigner()
  }
}

intellijPlatform {
  signing {
    certificateChain = providers.environmentVariable("CERTIFICATE_CHAIN")
    privateKey = providers.environmentVariable("PRIVATE_KEY")
    password = providers.environmentVariable("PRIVATE_KEY_PASSWORD")
  }
  publishing {
    token = providers.environmentVariable("PUBLISH_TOKEN")
  }
  pluginVerification {
    ides {
      ide("IC", "2024.3.5")
      recommended()
    }
  }
  pluginConfiguration {
    id = "ai.yaaif.jetbrains"
    name = "YAAIF Platform"
    version = project.version.toString()
    vendor {
      name = "BeezLabs US Inc"
      email = "kn@beezlabs.com"
      url = "https://yaaif.ai"
    }
    ideaVersion {
      sinceBuild = "243"
    }
  }
}

kotlin { jvmToolchain(21) }
