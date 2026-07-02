package com.cognizant.patterns.factory;

public abstract class DocumentFactory {

    // Factory method — subclasses decide which concrete Document to instantiate
    public abstract Document createDocument();

    // Optional: common logic that uses the factory method,
    // without knowing the concrete class it creates
    public Document openNewDocument() {
        Document doc = createDocument();
        doc.open();
        return doc;
    }
}