# SysDrv95 Java GUI

This is a Java Swing conversion of the sys_drv.95 web-based Windows 95-style desktop interface.

## Features

- Windows 95-style taskbar with Start button, tabs, and Log Out
- Start menu with programs (USC Website, Inspiration Board, Portfolios, etc.)
- Desktop icons for various applications including Solitaire
- Central content area mimicking Internet Explorer
- Side panel with music player (placeholder)
- Integrated Klondike Solitaire game

## How to Run

1. Ensure you have Java installed (JDK 8 or higher)
2. Navigate to the `java_gui` directory
3. Compile: `javac *.java`
4. Run: `java -cp . SysDrv95GUI`

Alternatively, use the provided JAR file:
- `java -jar SysDrv95.jar`

Or double-click `run.bat` to compile and run automatically.

## Desktop Icons

- **Solitaire**: Launches the Klondike Solitaire game
- **Music Player**: Placeholder for music player
- **Chess**: Placeholder for chess game
- **Media Player**: Placeholder for media player
- **Portfolio 1-2**: Opens PDF files using system default PDF viewer

## Start Menu

- USC Website: Opens USC website in browser
- Inspiration Board: Opens Pinterest link
- Portfolios: Submenu to open portfolio PDFs
- HTML, CSS, JS: Placeholder submenus
- Project Requisites: Submenu to open requisite PDFs

## Notes

- PDFs are opened using the system's default PDF viewer
- Music player buttons show dialogs (placeholders)
- The interface is designed for 1920x1080 resolution
- Assets (images, PDFs, MP3s) are located in the `final project assets` folder
- If running in a headless environment, the GUI may not display but the application will start