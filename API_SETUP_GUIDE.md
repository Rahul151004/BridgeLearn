# API Key Setup Guide

## Quick Setup

1. **Copy the template file:**
   ```bash
   cp api_keys.properties.template api_keys.properties
   ```

2. **Get your Hugging Face API key:**
   - Visit [Hugging Face Settings](https://huggingface.co/settings/tokens)
   - Create a new token (Read access is sufficient)
   - Copy the token

3. **Update the API key:**
   - Open `api_keys.properties`
   - Replace `your_hugging_face_api_key_here` with your actual API key
   - Save the file

4. **Build and run:**
   - The app will automatically use your API key
   - If no key is provided, the app falls back to intelligent local responses

## Security Notes

- ✅ The `api_keys.properties` file is automatically excluded from version control
- ✅ API keys are injected at build time, never hardcoded in source
- ✅ The template file can be safely committed to help other developers
- ❌ Never commit your actual API keys to version control

## Troubleshooting

**Problem**: API calls failing
- **Solution**: Check that your API key is valid and has the correct permissions

**Problem**: Build errors about missing API key
- **Solution**: Ensure `api_keys.properties` exists and contains the HF_API_KEY property

**Problem**: App works but no AI responses
- **Solution**: Check your internet connection and API key validity

## Testing Your Setup

1. Run the app
2. Go to the home screen
3. Try the AI prompt card with a question like "What is photosynthesis?"
4. If you see an AI response, your setup is working!
5. If you see a local response, check your API key configuration

## Free Tier Limits

Hugging Face provides generous free tier limits:
- 1000 requests per month for most models
- Rate limiting may apply during peak usage
- The app automatically falls back to local responses if limits are exceeded