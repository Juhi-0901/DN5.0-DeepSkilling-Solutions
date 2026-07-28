package com.deepskilling.factory;

/** Factory Method - subclasses decide which concrete Document to instantiate. */
public abstract class DocumentFactory {
    public abstract Document createDocument();
}
