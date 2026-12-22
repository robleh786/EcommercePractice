import { createContext, useContext, useState } from "react";

// 1. Capital 'S'
const SearchContext = createContext();

// 2. Capital 'S'
export function SearchProvider({ children }) {
    const [searchQuery, setSearchQuery] = useState("");

    return (
        <SearchContext.Provider value={{ searchQuery, setSearchQuery }}>
            {children}
        </SearchContext.Provider>
    );
}

// 3. Capital 'S' to match the context above
// eslint-disable-next-line react-refresh/only-export-components
export function useSearch() {
    return useContext(SearchContext);
}