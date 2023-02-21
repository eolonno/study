using System;


namespace Enigma {
  static class Enigmaaa {
    static char[,] rotor1Сonformity = new char[2, 26];
    static char[,] rotorBettaСonformity = new char[2, 26];
    static char[,] rotorGammaСonformity = new char[2, 26];

    static char[] alphEng = new char[] {  'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J',
                                              'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T',
                                              'U', 'V', 'W', 'X', 'Y', 'Z'};

    static char[] rotor1 = new char[] { 'E', 'K', 'M', 'F', 'L', 'G', 'D', 'Q', 'V', 'Z', 'N', 'T', 'O', 'W', 'Y', 'H', 'X', 'U', 'S', 'P', 'A', 'I', 'B', 'R', 'C', 'J' };

    static char[] rotorBetta = new char[] { 'L', 'E', 'Y', 'J', 'V', 'C', 'N', 'I', 'X', 'W', 'P', 'B', 'Q', 'M', 'D', 'R', 'T', 'A', 'K', 'Z', 'G', 'F', 'U', 'H', 'O', 'S' };

    static char[] rotorGamma = new char[]{'F', 'S', 'O', 'K', 'A', 'N', 'U', 'E', 'R', 'H',
                                              'M', 'B', 'T', 'I', 'Y', 'C', 'W', 'L', 'Q', 'P',
                                              'Z', 'X', 'V', 'G', 'J', 'D'};


    static char[,] reflectorB = new char[,] { { 'A','Y' }, { 'B', 'R' },
                                              {'C','U' }, {'D','H' },
                                              {'E','Q' },{'F','S' },
                                              {'G','L' },{'I','P' },
                                              { 'J','X' },{'K','N' },
                                              {'M','O' },{'T','Z' },
                                              { 'V','W' } };

    static int Li = 3, Mi = 1, Ri = 3;
    static int currentPositionL, currentPositionM, currentPositionR;
    static char[] startCombination = new char[3];
    static public void SetStartPossition(char a, char b, char c) {
      currentPositionL = Array.IndexOf(alphEng, a);
      currentPositionM = Array.IndexOf(alphEng, b);
      currentPositionR = Array.IndexOf(alphEng, c);
    }
    static public void AddPossition() {
      currentPositionL+=3;
      currentPositionM++;
      currentPositionR+=3;
    }
    static public void RotorsFilling() {
      for (int i = 0; i < 26; i++) {
        rotor1Сonformity[0, i] = rotor1[i];
        rotor1Сonformity[1, i] = alphEng[i];

        rotorBettaСonformity[0, i] = rotorBetta[i];
        rotorBettaСonformity[1, i] = alphEng[i];

        rotorGammaСonformity[0, i] = rotorGamma[i];
        rotorGammaСonformity[1, i] = alphEng[i];
      }
    }
    static public char DirectConversation_R_rotor(char a) {
      char current_letter = alphEng[(currentPositionR + Array.IndexOf(alphEng, a)) % 26];
      for (int i = 0; i < 26; i++) {
        if (rotor1Сonformity[1, i] == current_letter)
          return rotor1Сonformity[0, i];
      }
      return '\0';
    }
    static public char DirectConversation_M_rotor(char a) {
      char current_letter;
      int res = Array.IndexOf(alphEng, a) + currentPositionM - currentPositionR;
      if (res < 0) {
        res += 26;
      }
      current_letter = alphEng[res % 26];
      for (int i = 0; i < 26; i++) {
        if (rotorBettaСonformity[1, i] == current_letter)
          return rotorBettaСonformity[0, i];
      }
      return '\0';

    }
    static public char DirectConversation_L_rotor(char a) {
      char current_letter;
      int res = Array.IndexOf(alphEng, a) + currentPositionL - currentPositionM;
      if (res < 0) {
        res += 26;
      }
      current_letter = alphEng[res % 26];

      for (int i = 0; i < 26; i++) {
        if (rotorGammaСonformity[1, i] == current_letter)
          return rotorGammaСonformity[0, i];
      }
      return '\0';

    }
    static public char Conversation_Reflector(char a) {
      int res = Array.IndexOf(alphEng, a) - currentPositionL;
      if (res < 0) {
        res += 26;
      }
      char current_letter = alphEng[res % 26];
      for (int i = 0; i < 13; i++) {
        if (reflectorB[i, 0] == current_letter)
          return reflectorB[i, 1];
        if (reflectorB[i, 1] == current_letter)
          return reflectorB[i, 0];
      }
      return '\0';
    }
    static public char BackConversation_L_rotor(char a) {
      char current_letter;
      int res = Array.IndexOf(alphEng, a) + currentPositionL;
      if (res < 0) {
        res += 26;
      }
      current_letter = alphEng[res % 26];
      for (int i = 0; i < 26; i++) {
        if (rotorGammaСonformity[0, i] == current_letter)
          return rotorGammaСonformity[1, i];
      }
      return '\0';


    }
    static public char BackConversation_M_rotor(char a) {
      char current_letter;
      int res = Array.IndexOf(alphEng, a) - (currentPositionL - currentPositionM);
      if (res < 0) {
        res += 26;
      }
      current_letter = alphEng[res % 26];
      for (int i = 0; i < 26; i++) {
        if (rotorBettaСonformity[0, i] == current_letter)
          return rotorBettaСonformity[1, i];
      }
      return '\0';

    }
    static public char BackConversation_R_rotor(char a) {
      char current_letter;
      int res = Array.IndexOf(alphEng, a) - (currentPositionM - currentPositionR);
      if (res < 0) {
        res += 26;
      }
      current_letter = alphEng[res % 26];
      for (int i = 0; i < 26; i++) {
        if (rotor1Сonformity[0, i] == current_letter)
          return rotor1Сonformity[1, i];
      }
      return '\0';

    }
    static public char BackConversationFinish(char a) {
      int res = Array.IndexOf(alphEng, a) - currentPositionR;
      if (res < 0) {
        res += 26;
      }
      return alphEng[res % 26];

    }
    static public char Encryption(char a) {
      AddPossition();
      return (BackConversationFinish(
              BackConversation_R_rotor(
              BackConversation_M_rotor(
              BackConversation_L_rotor(
              Conversation_Reflector(
              DirectConversation_L_rotor(
              DirectConversation_M_rotor(
              DirectConversation_R_rotor(a)))))))));
    }
  }
}
