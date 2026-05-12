package com.rekahdo.library_management_system;

import com.rekahdo.library_management_system.services.LibraryService;
import com.rekahdo.library_management_system.utilities.DatabaseUtil;

import java.io.IOException;

public final class EntryPoint {

    static void main() throws IOException {
        DatabaseUtil.migrateDb();

        LibraryService.lunch();
    }

}
