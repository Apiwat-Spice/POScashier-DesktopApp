# 🧾 POS Cashier — Java Desktop App

A Java Swing point-of-sale (POS) desktop application with real-time webcam barcode/QR scanning, product catalog management, and automated receipt and change calculation—built for small retail checkout workflows without requiring external database setup.

> **Project Summary PDF:** [docs/POS-project-summary.pdf](./docs/POS-project-summary.pdf)
>
> **Team Project (5 members — Software Construction):**
> - **Apiwat-Spice (My Role):** Receipt & Bill Summary module (`src/Window_Class/Receipt.java` — itemized table loading, total calculation, plastic bag add-on, payment/change calculation, and checkout audio feedback)
> - **Teammates:** Login system (`LoginFrame`), webcam barcode scanner (`Menu`), product management (`AddItem`), and Swing GUI layout.

---

## ✨ Features / Why Use It

Unlike heavier POS tools that require a dedicated barcode gun and SQL server, this desktop app runs directly on any Java-enabled computer with a standard webcam and lightweight flat-file storage.

- **Webcam Barcode & QR Code Scanning**: Uses `webcam-capture` + Google **ZXing** (`core` / `javase`) to scan product barcodes in real time, with manual product code entry as a fallback (`Menu.java`).
- **Receipt & Checkout Summary**: Displays scanned items, supports one-click plastic bag add-ons, computes totals, validates cash payment, calculates customer change, and plays audio cues (`Receipt.java`).
- **Product Catalog CRUD**: Add, edit inline in the table, or delete products directly in `src/All_File/product.txt` (`AddItem.java`).
- **Cashier Authentication**: Login and new-account creation backed by `src/All_File/user.txt`, including password visibility toggle (`LoginFrame.java`).
- **Audio Feedback**: Plays `.WAV` sound effects for successful scans (`ScannerSound.WAV`), checkout (`CheckBill.WAV`), and cancellation (`Cancel.WAV`).
- **Zero External DB Setup**: All required `.jar` libraries are bundled in `lib/` with relative NetBeans paths so the repo runs immediately after cloning.

---

## 🚀 Getting Started

### Prerequisites

- **Java Development Kit (JDK)** 17+ (tested with JDK 21/24 & Apache NetBeans IDE 23)
- **Apache NetBeans IDE 23** *(optional — you can also compile and run directly from the command line)*
- A **webcam** (30 FPS recommended for reliable barcode/QR detection; manual code entry works without a webcam)

### Option A: Run in Apache NetBeans IDE (Recommended)

1. **Clone the repository**
   ```bash
   git clone https://github.com/Apiwat-Spice/POScashier-DesktopApp.git
   cd POScashier-DesktopApp
   ```
2. Open **Apache NetBeans IDE** -> **File → Open Project** -> select the cloned `POScashier-DesktopApp` folder.
3. Click **Run Project (`F6`)** — `Window_Class.LoginFrame` launches automatically.

### Option B: Compile & Run from the Command Line

**Windows (PowerShell):**
```powershell
git clone https://github.com/Apiwat-Spice/POScashier-DesktopApp.git
cd POScashier-DesktopApp

mkdir -Force build\classes
javac -cp "lib/*" -d build\classes src\Window_Class\*.java
java -cp "build\classes;lib/*" Window_Class.LoginFrame
```

**macOS / Linux:**
```bash
git clone https://github.com/Apiwat-Spice/POScashier-DesktopApp.git
cd POScashier-DesktopApp

mkdir -p build/classes
javac -cp "lib/*" -d build/classes src/Window_Class/*.java
java -cp "build/classes:lib/*" Window_Class.LoginFrame
```

---

## 💡 Usage

### Demo Login Credentials (`src/All_File/user.txt`)

| Username | Password |
| :--- | :--- |
| `admin` | `1234` |
| `cashier` | `1234` |

*(You can also register a new account directly from the Login window.)*

### Example Checkout Flow

1. **Input (Login & Scan):**
   - Sign in with `admin` / `1234`.
   - Scan a product barcode via webcam (or type a sample code from `src/All_File/product.txt`, e.g., `001` for `Apple — 10.0` or `008` for `Strawberry — 30.0`, and confirm).
   - Click **Receipt / Checkout** (`Receipt.java`), optionally add a plastic bag (`+1`), enter cash received (e.g., `100`), and calculate change.
2. **Output:**
   - The cart writes scanned items to `src/All_File/Receipt.txt` (e.g., `001,Apple,10.0` and `008,Strawberry,30.0`).
   - The Receipt screen displays itemized prices, **Total = `40.0`**, **Payment = `100`**, **Change = `60.0`**, and plays `CheckBill.WAV`.

---

## ⚙️ Configuration

No environment variables are required. Runtime data and bundled dependencies are configured via local files relative to the project root:

| Path | Format / Purpose | Description |
| :--- | :--- | :--- |
| `src/All_File/user.txt` | `username,password` (CSV) | Authorized cashier accounts |
| `src/All_File/product.txt` | `code,name,price` (CSV) | Product catalog matched against scanned/entered barcodes |
| `src/All_File/Receipt.txt` | `code,name,price` (CSV) | Active checkout cart items passed from `Menu` to `Receipt` |
| `src/All_File/*.WAV` | Audio assets | `ScannerSound.WAV`, `CheckBill.WAV`, `Cancel.WAV` |
| `lib/*.jar` | Bundled JARs | `webcam-capture-0.3.12`, `bridj-0.6.2-windows-only`, ZXing (`core-3.3.0`, `javase-3.3.0`), `AbsoluteLayout`, `slf4j` / `log4j` |
| `nbproject/project.properties` | NetBeans Ant config | JDK target (`21`), main class (`Window_Class.LoginFrame`), and relative `lib/` classpath |

> **Important:** Always run the application from the repository root directory so relative paths (`src/All_File/...`) resolve properly.

---

## 🤝 Contributing & License

### Contributing

1. Fork this repository.
2. Create a feature branch: `git checkout -b feat/your-feature`.
3. Verify compilation with `javac -cp "lib/*" -d build/classes src/Window_Class/*.java`.
4. Commit your changes and open a Pull Request.

### License

Distributed under the **MIT License**. See [LICENSE](./LICENSE) for details.
