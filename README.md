# Mable Companion

Mable Companion is a very small library that helps mods work with [Mable](https://github.com/BlackBoxCreations/Mable) on Minecraft 26.3, for Fabric and NeoForge.

It's meant to be shipped inside your mod. Every method has a safe default, so your mod also runs without Mable. When Mable is
installed, it takes over and gives the real answers.

## Getting started

Mable Companion isn't on a public Maven yet. Run `./gradlew publishToMavenLocal` in this project once, then add the part for your
platform to your `build.gradle`:

### NeoForge

<details>
  <summary>Click to expand</summary>

```groovy
repositories {
    mavenLocal()
}

dependencies {
    jarJar(api("org.blackboxcreative.mable-companion:mable-companion-neoforge-26.3:1.0.0"))
}
```

</details>

### Fabric

<details>
  <summary>Click to expand</summary>

```groovy
repositories {
    mavenLocal()
}

dependencies {
    include(api("org.blackboxcreative.mable-companion:mable-companion-fabric-26.3:1.0.0"))
}
```

</details>

### Common

<details>
  <summary>Click to expand</summary>

```groovy
repositories {
    mavenLocal()
}

dependencies {
    api("org.blackboxcreative.mable-companion:mable-companion-common-26.3:1.0.0")
}
```

</details>

On NeoForge, always ship the `neoforge` file and never the `common` one. NeoForge sees two different files as two mods with the
same id and refuses to start.

## Making your mod work with Mable

Mable calls a moving build a sub-level. Its blocks are stored in a plot, an area of the same world with very large coordinates.

### Working with positions

A block on a moving build has its position in the plot, far away from where players see it. This is how you find out whether a
position belongs to one:

```java
Level level = ...;

// The loaded sub-level that has this position in its plot, or null
SubLevelAccess subLevel = MableCompanion.INSTANCE.getContaining(level, pos);

// Whether the position is anywhere in the plot area
boolean inPlotGrid = MableCompanion.INSTANCE.isInPlotGrid(level, pos);
```

### Projecting positions

A `SubLevelAccess` has a pose for the current tick, the last tick and the frame being drawn. A pose turns plot positions into
world positions and back.

```java
Vec3 position = ...;
SubLevelAccess subLevel = MableCompanion.INSTANCE.getContaining(level, position);

if (subLevel != null) {
    Pose3dc pose = subLevel.logicalPose();
    position = pose.transformPosition(position);
}
```

There's a shorter way that does the same and leaves ordinary positions alone:

```java
position = MableCompanion.INSTANCE.projectOutOfSubLevel(level, position);
```

### Distance checks

If one of two points is on a moving build, comparing them directly gives a huge distance. Use this instead:

```java
Vec3 a = ...;
Vec3 b = ...;

// Wrong as soon as one of them is in a plot
double wrong = a.distanceToSqr(b);

// The real distance in the world
double distanceSquared = MableCompanion.INSTANCE.distanceSquaredWithSubLevels(level, a, b);
```

Mable already corrects these vanilla methods, so you can keep using them:

```java
Entity#distanceToSqr(double x, double y, double z);
Entity#distanceToSqr(Vec3 vec3);
Entity#distanceToSqr(Entity entity);
Entity#distanceTo(Entity entity);
```

## Coming from Sable Companion

The methods are the same. Change the package from `dev.ryanhcode.sable.companion` to `org.blackboxcreative.mable.companion`, and
`SableCompanion` to `MableCompanion`.

## Credits

Mable Companion is [Sable Companion](https://github.com/ryanhcode/sable-companion) 1.6.0 by RyanHCode and Ocelot, ported to 26.3 by
BlackBoxCreations. It's under the MIT License, see `LICENSE`.

Please report problems on our [issue tracker](https://github.com/BlackBoxCreations/MableCompanion/issues) and not to the Sable team.
