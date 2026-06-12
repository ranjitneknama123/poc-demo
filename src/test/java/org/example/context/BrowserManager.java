package org.example.context;

import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;

public class BrowserManager {

    private static final ThreadLocal<Playwright> playwright =
            new ThreadLocal<>();

    private static final ThreadLocal<Browser> browser =
            new ThreadLocal<>();

    private static final ThreadLocal<BrowserContext> context =
            new ThreadLocal<>();

    private static final ThreadLocal<Page> page =
            new ThreadLocal<>();


    public static void initializeBrowser(boolean headed) {

        playwright.set(Playwright.create());

        Browser browserInstance;

        if (headed) {
            browserInstance =
                    playwright.get()
                            .chromium()
                            .launch(
                                    new BrowserType.LaunchOptions()
                                            .setHeadless(false)
                            );
        } else {
            browserInstance =
                    playwright.get()
                            .chromium()
                            .launch();
        }

        browser.set(browserInstance);

        context.set(browser.get().newContext());

        page.set(context.get().newPage());
    }


    public static Page getPage() {
        return page.get();
    }

    public static BrowserContext getContext() {
        return context.get();
    }

    public static Browser getBrowser() {
        return browser.get();
    }


    public static void closeBrowser() {

        if (page.get() != null)
            page.get().close();

        if (context.get() != null)
            context.get().close();

        if (browser.get() != null)
            browser.get().close();

        if (playwright.get() != null)
            playwright.get().close();

        page.remove();
        context.remove();
        browser.remove();
        playwright.remove();
    }
}