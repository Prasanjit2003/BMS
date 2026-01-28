import { createSlice, PayloadAction } from "@reduxjs/toolkit";

interface UiState {
  globalLoading: boolean;
  errorMessage: string | null;
}

const initialState: UiState = {
  globalLoading: false,
  errorMessage: null,
};

const uiSlice = createSlice({
  name: "ui",
  initialState,
  reducers: {
    showLoader: (state) => {
      state.globalLoading = true;
    },
    hideLoader: (state) => {
      state.globalLoading = false;
    },
    setError: (state, action: PayloadAction<string>) => {
      state.errorMessage = action.payload;
    },
    clearError: (state) => {
      state.errorMessage = null;
    },
  },
});

export const {
  showLoader,
  hideLoader,
  setError,
  clearError,
} = uiSlice.actions;

export default uiSlice.reducer;
