MAIN = KeyboardPicker
SRC_FILES = KeyboardPicker.java
CLASSES = $(SRC_FILES:.java=.class)

JAVAC = javac
JFLAGS =

all: $(CLASSES)

%.class: %.java
	$(JAVAC) $(JFLAGS) $<

run: $(CLASSES)
	java $(MAIN)

clean:
	rm -f $(CLASSES)

.PHONY: all run clean