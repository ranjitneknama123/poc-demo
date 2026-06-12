# TestNG Configuration Examples for Parallel Execution

This folder contains different `testng.xml` configurations for various execution scenarios.

## 📁 Available Configurations

### 1. **testng-sequential.xml** - Sequential Execution
```bash
mvn clean test -DsuiteXmlFile=testng-sequential.xml
```
- Single thread
- Best for debugging
- Slowest execution (~120 seconds for 4 tests)

### 2. **testng-parallel-methods.xml** - Parallel Methods (Recommended)
```bash
mvn clean test -DsuiteXmlFile=testng-parallel-methods.xml
```
- 4 threads by default
- Parallel scenario execution
- Fast (~30 seconds for 4 tests)
- **✅ RECOMMENDED FOR CUCUMBER**

### 3. **testng-parallel-methods-advanced.xml** - Advanced Parallel
```bash
mvn clean test -DsuiteXmlFile=testng-parallel-methods-advanced.xml
```
- Multiple test classes
- Parallel execution
- For complex projects

### 4. **testng-parallel-classes.xml** - Parallel Classes
```bash
mvn clean test -DsuiteXmlFile=testng-parallel-classes.xml
```
- Runs different test classes in parallel
- Less useful for single Cucumber runner

### 5. **testng-performance-tuned.xml** - Performance Tuned
```bash
mvn clean test -DsuiteXmlFile=testng-performance-tuned.xml
```
- Optimized settings
- Increased verbosity
- Better diagnostics

## 🚀 Quick Start

**For Parallel Execution with 4 threads:**
```bash
mvn clean test -DsuiteXmlFile=testng-parallel-methods.xml
```

**Override thread count:**
```bash
mvn clean test -DsuiteXmlFile=testng-parallel-methods.xml -Dthread-count=2
```

**Generate report after run:**
```bash
mvn clean test -DsuiteXmlFile=testng-parallel-methods.xml
mvn allure:serve
```

## 📊 Performance Comparison

| Configuration | Threads | Time (est) | Best For |
|---------------|---------|-----------|----------|
| Sequential | 1 | ~120s | Debugging |
| Parallel Methods (2) | 2 | ~60s | Limited resources |
| Parallel Methods (4) | 4 | ~30s | **Recommended** |
| Parallel Methods (8) | 8 | ~15s | High-end systems |

## ⚠️ Thread Count Guidelines

Choose based on your system:

- **2 threads**: Limited resources, CI/CD pipeline
- **4 threads**: ✅ **Standard - good balance**
- **8 threads**: Powerful workstation
- **16+ threads**: High-performance server

## 🔧 Customization

All configurations are editable. Common parameters to adjust:

```xml
<!-- Change thread count -->
<suite parallel="methods" thread-count="4">

<!-- Change verbosity (1=low, 2=medium, 3=high) -->
<suite verbose="2">

<!-- Preserve execution order -->
<test preserve-order="true">
```

## 📝 Environment Setup

1. Ensure BrowserManager is using ThreadLocal (✅ Already done)
2. Update hooks to handle parallel cleanup
3. Ensure test data isolation
4. Monitor system resources during execution

## ✅ Status

Ready to use! Start with `testng-parallel-methods.xml` for optimal performance.

