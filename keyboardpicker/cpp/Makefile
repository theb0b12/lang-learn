
# THE NAME OF YOUR PROJECT
PROJECT = keybpick
# ALL CPP COMPILABLE IMPLEMENTATION FILES THAT MAKE UP THE PROJECT
SRC_FILES = keyboardpicker.cpp

# NO EDITS BELOW THIS LINE
CXX = g++
CPPVERSION = -std=c++17

OBJECTS = $(SRC_FILES:.cpp=.o)

TARGET = $(PROJECT)
DEL = rm -f

all: $(TARGET)

$(TARGET): $(OBJECTS)
	$(CXX) -o $@ $^

.cpp.o:
	$(CXX) $(CPPVERSION) -o $@ -c $<

clean:
	$(DEL) $(TARGET) $(OBJECTS)

run: all
	./$(TARGET)
	
.PHONY: all clean