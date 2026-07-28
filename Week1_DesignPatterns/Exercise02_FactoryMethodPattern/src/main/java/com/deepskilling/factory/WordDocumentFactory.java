package com.deepskilling.factory;

public class WordDocumentFactory extends DocumentFactory {
    @Override public Document createDocument() { return new WordDocument(); }
}
