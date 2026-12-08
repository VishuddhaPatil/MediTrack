
package com.airtribe.meditrack.interfaces;

import java.util.List;

public interface Searchable<T> {

    T searchById(int id);

    List<T> searchByName(String name);
}
