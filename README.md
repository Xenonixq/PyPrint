# PyPrint

[![](https://jitpack.io/v/Xenonixq/PyPrint.svg)](https://jitpack.io/#Xenonixq/PyPrint)

Печать в консоль в стиле Python (`print(...)`) для Java.

## Installation

1. Add the JitPack repository to `settings.gradle`:

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}

2. Add the dependency to `build.gradle`:

dependencies {
    implementation 'com.github.Xenonixq:PyPrint:1.0'
}

## Usage

import static pp.pyprint.print;
