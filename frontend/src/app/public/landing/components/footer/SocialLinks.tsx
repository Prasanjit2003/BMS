import { SOCIAL_LINKS } from "../../constants/socialLinks";

const SocialLinks = () => {
  return (
    <div>
      <h4 className="text-sm font-semibold text-gray-800 mb-2">
        Follow Us
      </h4>
      <div className="flex gap-4">
        <a
          href={SOCIAL_LINKS.LINKEDIN}
          target="_blank"
          rel="noreferrer"
          className="text-gray-600 hover:text-blue-600"
        >
          LinkedIn
        </a>
        <a
          href={SOCIAL_LINKS.TWITTER}
          target="_blank"
          rel="noreferrer"
          className="text-gray-600 hover:text-blue-600"
        >
          Twitter
        </a>
        <a
          href={SOCIAL_LINKS.FACEBOOK}
          target="_blank"
          rel="noreferrer"
          className="text-gray-600 hover:text-blue-600"
        >
          Facebook
        </a>
      </div>
    </div>
  );
};

export default SocialLinks;
