# Particle Fire

Particle Fire is implemented in C with SDL3, Java with Swing, Python with
Pygame, and QB64. Each implementation renders the same 800x600 particle
animation with 2,000 particles.

## FPS counter

Each implementation prints its FPS to the terminal about once per second. The
value is the number of completed animation-loop iterations per second, including
the implementation's normal frame delay or limit.

Pass `--uncapped` to remove application-level frame limiting:

| Implementation | Normal behavior | `--uncapped` behavior |
| --- | --- | --- |
| C | 2 ms delay after each frame | Removes the delay |
| Java | 2 ms delay after each loop | Removes the delay |
| Python | Limited to 60 FPS | Removes the 60 FPS limit |
| QB64 | Already unrestricted | Accepted for command consistency |

Uncapped mode does not disable synchronization imposed by a graphics driver,
window compositor, or display server. Java's number measures completed game-loop
iterations; Swing may combine multiple asynchronous `repaint()` requests into a
single screen paint.

Press Escape or close the animation window to exit.

## C / SDL3

Requirements:

- CMake 3.20 or newer
- A C compiler supported by SDL3
- Git and an internet connection for CMake to fetch SDL3 on the first build

Configure and build from the repository root:

```sh
cmake -S C/ParticleFire -B C/ParticleFire/build -DCMAKE_BUILD_TYPE=Release
cmake --build C/ParticleFire/build --config Release
```

Run:

```sh
./C/ParticleFire/build/pixelfire
./C/ParticleFire/build/pixelfire --uncapped
```

## Java / Swing

A JDK is required. From the repository root:

```sh
cd Java
javac HslRgb.java Main.java Particle.java Screen.java Swarm.java
java Main
java Main --uncapped
```

## Python / Pygame

Python 3 with NumPy and Pygame is required. Install the dependencies and run
from the repository root:

```sh
python -m pip install numpy pygame
python Python/particle_fire.py
python Python/particle_fire.py --uncapped
```

## QB64

Compile with QB64 Phoenix Edition from the repository root. The `-x` option
compiles without opening the IDE and reports build progress in the terminal:

```sh
qb64pe -x QBasic/particle.bas -o particle-fire-qbasic
./particle-fire-qbasic
./particle-fire-qbasic --uncapped
```

If `qb64pe` is not on `PATH`, replace it with the path to the QB64-PE
executable.
