# PyPrint

[![](https://jitpack.io/v/Xenonixq/PyPrint.svg)](https://jitpack.io/#Xenonixq/PyPrint)

## Installation

1. Add the JitPack repository to `settings.gradle`:

```groovy
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```

2. Add the dependency to `build.gradle`:

```groovy
dependencies {
    implementation 'com.github.Xenonixq:PyPrint:1.0'
}
```

## Usage

```java
import static pp.pyprint.print;
```
